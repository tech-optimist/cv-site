const nameReplay = document.querySelector(".name-replay");
const octopusButton = document.querySelector(".octopus-button");
const skillCloud = document.querySelector("#skill-cloud");
const skillMotion = document.querySelector("#toggle-skills-motion");
const reducedMotion = window.matchMedia("(prefers-reduced-motion: reduce)");

function updateMotionControls() {
  nameReplay.disabled = reducedMotion.matches;
  octopusButton.disabled = reducedMotion.matches;
  skillMotion.hidden = reducedMotion.matches;
}

function restartAnimation(element, className) {
  element.classList.remove(className);
  // Resolve the removed animation before applying it again.
  void element.offsetWidth;
  element.classList.add(className);
}

updateMotionControls();
reducedMotion.addEventListener("change", updateMotionControls);
nameReplay.addEventListener("click", () => {
  restartAnimation(nameReplay, "name-animated");
});

function tickleOctopus() {
  octopusButton.classList.remove("octopus-intro");
  restartAnimation(octopusButton, "octopus-tickled");
}

octopusButton.addEventListener("pointerenter", (event) => {
  if (event.pointerType === "mouse" && !octopusButton.disabled) {
    tickleOctopus();
  }
});
octopusButton.addEventListener("click", tickleOctopus);

if (!reducedMotion.matches && "IntersectionObserver" in window) {
  const note = document.querySelector(".octopus-note");
  const revealThreshold = 0.45;
  const observer = new IntersectionObserver(([entry]) => {
    if (entry.intersectionRatio >= revealThreshold) {
      note.classList.add("ink-revealed");
      octopusButton.classList.remove("octopus-tickled");
      octopusButton.classList.add("octopus-intro");
      observer.disconnect();
    }
  }, { threshold: revealThreshold });

  note.classList.add("ink-ready");
  observer.observe(note);
}

skillMotion.addEventListener("click", () => {
  const paused = skillCloud.classList.toggle("motion-paused");
  skillMotion.textContent = paused ? "Resume motion" : "Pause motion";
});
skillCloud.classList.add("motion-ready");

const positions = [...document.querySelectorAll(".position")];
const togglePositions = document.querySelector("#toggle-positions");

function updateExpandLabel() {
  togglePositions.textContent = positions.every((position) => position.open)
    ? "Collapse all"
    : "Expand all";
}

togglePositions.hidden = false;
togglePositions.addEventListener("click", () => {
  const shouldOpen = positions.some((position) => !position.open);
  for (const position of positions) {
    position.open = shouldOpen;
  }
  updateExpandLabel();
});

for (const position of positions) {
  position.addEventListener("toggle", () => {
    updateExpandLabel();
    if (position.open) {
      window.umami?.track("expand_experience", { position: position.dataset.position });
    }
  });
}

const runButton = document.querySelector("#run-tests");
const passedCount = document.querySelector("#passed-count");
const results = document.querySelectorAll(".demo-result");

function setRunState(result, state) {
  result.dataset.state = state.toLowerCase();
  result.querySelector(".result-state").textContent = state;
}

runButton.hidden = false;
runButton.addEventListener("click", async () => {
  runButton.disabled = true;
  runButton.textContent = "Running…";
  passedCount.textContent = "0";
  for (const result of results) {
    setRunState(result, "Pending");
  }

  let passed = 0;
  for (const result of results) {
    setRunState(result, "Running");
    await new Promise((resolve) => setTimeout(resolve, 650));
    setRunState(result, "Passed");
    passedCount.textContent = String(++passed);
  }

  runButton.textContent = "Run";
  runButton.disabled = false;
});
