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
