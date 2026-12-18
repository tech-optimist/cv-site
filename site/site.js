const nameReplay = document.querySelector(".name-replay");
const reducedMotion = window.matchMedia("(prefers-reduced-motion: reduce)");

function updateNameReplay() {
  nameReplay.disabled = reducedMotion.matches;
}

updateNameReplay();
reducedMotion.addEventListener("change", updateNameReplay);
nameReplay.addEventListener("click", () => {
  nameReplay.classList.remove("name-animated");
  // Resolve the removed animation before applying it again.
  void nameReplay.offsetWidth;
  nameReplay.classList.add("name-animated");
});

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
