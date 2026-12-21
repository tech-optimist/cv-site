const nameReplay = document.querySelector(".name-replay");
const octopusNote = document.querySelector(".octopus-note");
const octopusButton = document.querySelector(".octopus-button");
const octopusInk = document.querySelector(".octopus-ink");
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
  restartAnimation(octopusButton, "octopus-tickled");
}

octopusButton.addEventListener("pointerenter", (event) => {
  if (event.pointerType === "mouse" && !octopusButton.disabled) {
    tickleOctopus();
    window.umami?.track("tickle_octopus", { interaction: "hover" });
  }
});
octopusButton.addEventListener("click", () => {
  tickleOctopus();
  window.umami?.track("tickle_octopus", { interaction: "activate" });
});

let octopusTimer;
const revealThreshold = 0.45;
const octopusObserver = "IntersectionObserver" in window
  ? new IntersectionObserver(([entry]) => {
    if (octopusNote.dataset.state === "waiting" && entry.intersectionRatio >= revealThreshold) {
      octopusObserver.disconnect();
      showOctopusNote();
    }
  }, { threshold: revealThreshold })
  : null;

function showOctopusNote() {
  octopusButton.classList.remove("octopus-tickled");
  octopusNote.dataset.state = "visible";
  if (document.activeElement === octopusInk) {
    octopusButton.focus({ preventScroll: true });
  }

  octopusTimer = setTimeout(() => {
    octopusNote.dataset.state = "inked";
    if (document.activeElement === octopusButton) {
      octopusInk.focus({ preventScroll: true });
    }
  }, 4000);
}

function clearOctopusInk() {
  if (octopusNote.dataset.state === "inked") {
    showOctopusNote();
  }
}

function updateOctopusMotion() {
  clearTimeout(octopusTimer);
  octopusObserver?.disconnect();
  delete octopusNote.dataset.state;
  if (!reducedMotion.matches && octopusObserver) {
    octopusNote.dataset.state = "waiting";
    octopusObserver.observe(octopusNote);
  }
}

octopusInk.addEventListener("pointermove", (event) => {
  if (event.pointerType === "mouse") {
    clearOctopusInk();
  }
});
octopusInk.addEventListener("click", clearOctopusInk);
reducedMotion.addEventListener("change", updateOctopusMotion);
updateOctopusMotion();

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
const testDetails = document.querySelector(".demo-details");

testDetails.addEventListener("toggle", () => {
  if (testDetails.open) {
    window.umami?.track("expand_test_details");
  }
});

for (const testCase of testDetails.querySelectorAll(".demo-case")) {
  testCase.addEventListener("toggle", () => {
    if (testCase.open) {
      window.umami?.track("expand_test_case", { test: testCase.dataset.test });
    }
  });
}

function setRunState(result, state) {
  result.dataset.state = state.toLowerCase();
  result.querySelector(".result-state").textContent = state;
}

runButton.hidden = false;
runButton.addEventListener("click", async () => {
  runButton.disabled = true;
  window.umami?.track("run_test_demo");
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
