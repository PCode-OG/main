
"use strict";

document.addEventListener("DOMContentLoaded", () => {

  // GET HTML ELEMENTS
  const root = document.documentElement;

  const sizeInput = document.getElementById("size");
  const sizeOutput = document.getElementById("size-out");

  const themeInputs = document.querySelectorAll('input[name="theme"]');

  const roomyInput = document.getElementById("roomy");
  const rulerToggle = document.getElementById("ruler-toggle");
  const ruler = document.getElementById("ruler");

  const listenButton = document.getElementById("listen");
  const resetButton = document.getElementById("reset");

  const intro = document.getElementById("intro");
  const status = document.getElementById("status");

  // 1. TEXT SIZE ADJUSTMENT
  function changeTextSize() {
    const size = sizeInput.value;

    root.style.fontSize = `${size}%`;
    sizeOutput.textContent = `${size}%`;

    saveSettings();
  }

  sizeInput.addEventListener("input", changeTextSize);


  // 2. COLOR THEME
  function changeTheme() {
    const selectedTheme = document.querySelector(
      'input[name="theme"]:checked'
    );

    if (!selectedTheme) return;

    root.dataset.theme = selectedTheme.value;

    saveSettings();
  }

  themeInputs.forEach((input) => {
    input.addEventListener("change", changeTheme);
  });


  // 3. ROOMIER SPACING
  function changeSpacing() {
    root.dataset.spacing = roomyInput.checked
      ? "roomy"
      : "standard";

    saveSettings();
  }

  roomyInput.addEventListener("change", changeSpacing);


 
  function moveReadingGuide(y) {
    if (!rulerToggle.checked) return;

    ruler.style.display = "block";
    ruler.style.position = "fixed";
    ruler.style.left = "0";
    ruler.style.width = "100%";
    ruler.style.height = "2.5rem";
    ruler.style.top = `${Math.max(0, y - 20)}px`;
    ruler.style.pointerEvents = "none";
    ruler.style.zIndex = "9999";
    ruler.style.background = "transparent";
    ruler.style.boxShadow =
      "0 0 0 9999px rgba(0, 0, 0, 0.35)";
  }

  function toggleReadingGuide() {
    if (rulerToggle.checked) {
      ruler.hidden = false;
      ruler.style.display = "block";
      moveReadingGuide(window.innerHeight / 2);
    } else {
      ruler.hidden = true;
      ruler.style.display = "none";
    }

    saveSettings();
  }

  rulerToggle.addEventListener("change", toggleReadingGuide);

  document.addEventListener("pointermove", (event) => {
    moveReadingGuide(event.clientY);
  });

  document.addEventListener("focusin", (event) => {
    const position = event.target.getBoundingClientRect();
    moveReadingGuide(position.top + position.height / 2);
  });

  document.addEventListener("keydown", (event) => {
    if (event.key === "Escape" && rulerToggle.checked) {
      rulerToggle.checked = false;
      toggleReadingGuide();
    }
  });


 
  listenButton.addEventListener("click", () => {

    if (!("speechSynthesis" in window)) {
      status.textContent =
        "Sorry, your browser does not support text-to-speech.";
      return;
    }

    if (window.speechSynthesis.speaking) {
      window.speechSynthesis.cancel();
      listenButton.textContent = "Listen to the introduction";
      status.textContent = "Reading stopped.";
      return;
    }

    const speech = new SpeechSynthesisUtterance(
      intro.textContent
    );

    speech.lang = "en-US";
    speech.rate = 0.9;

    speech.onend = () => {
      listenButton.textContent = "Listen to the introduction";
      status.textContent = "Finished reading the introduction.";
    };

    speech.onerror = () => {
      listenButton.textContent = "Listen to the introduction";
      status.textContent = "Unable to play the introduction.";
    };

    window.speechSynthesis.speak(speech);

    listenButton.textContent = "Stop listening";
    status.textContent = "Reading the introduction.";
  });


  
  function saveSettings() {
    const selectedTheme = document.querySelector(
      'input[name="theme"]:checked'
    );

    const settings = {
      size: sizeInput.value,
      theme: selectedTheme ? selectedTheme.value : "light",
      roomy: roomyInput.checked
    };

    try {
      localStorage.setItem(
        "accessibilitySettings",
        JSON.stringify(settings)
      );
    } catch (error) {
      console.warn("Unable to save settings.", error);
    }
  }

  function loadSettings() {
    try {
      const saved = localStorage.getItem("accessibilitySettings");

      if (!saved) return;

      const settings = JSON.parse(saved);

      if (settings.size) {
        sizeInput.value = settings.size;
        changeTextSize();
      }

      if (settings.theme) {
        const theme = document.getElementById(
          `t-${settings.theme}`
        );

        if (theme) {
          theme.checked = true;
          changeTheme();
        }
      }

      if (typeof settings.roomy === "boolean") {
        roomyInput.checked = settings.roomy;
        changeSpacing();
      }

    } catch (error) {
      console.warn("Unable to load saved settings.", error);
    }
  }


  
  resetButton.addEventListener("click", () => {

    window.speechSynthesis?.cancel();

    sizeInput.value = 100;
    document.getElementById("t-light").checked = true;

    roomyInput.checked = false;
    rulerToggle.checked = false;

    changeTextSize();
    changeTheme();
    changeSpacing();
    toggleReadingGuide();

    listenButton.textContent = "Listen to the introduction";

    status.textContent = "All settings have been reset.";

    try {
      localStorage.removeItem("accessibilitySettings");
    } catch (error) {
      console.warn("Unable to clear saved settings.", error);
    }
  });


  
  const commonForm = document.getElementById("form-common");

  commonForm.addEventListener("submit", (event) => {
    event.preventDefault();

    status.textContent =
      "Your email is valid. This demo does not send emails.";
  });


  
  const goodForm = document.getElementById("form-good");

  const goodEmail = document.getElementById("g-email");
  const errorMessage = document.getElementById("g-error");
  const successMessage = document.getElementById("g-ok");

  goodEmail.addEventListener("input", () => {
    errorMessage.hidden = true;
    successMessage.hidden = true;
    goodEmail.removeAttribute("aria-invalid");
  });

  goodEmail.addEventListener("invalid", () => {
    errorMessage.hidden = false;
    successMessage.hidden = true;
    goodEmail.setAttribute("aria-invalid", "true");
  });

  goodForm.addEventListener("submit", (event) => {
    event.preventDefault();

    errorMessage.hidden = true;
    successMessage.hidden = false;

    successMessage.querySelector("span:last-child").textContent =
      "Your email is valid. This demo does not send emails.";
  });


  // 10. CHECKLIST PROGRESS
  const checklist = document.getElementById("checklist");
  const progressText = document.getElementById("progress-text");
  const barFill = document.getElementById("bar-fill");

  const checkboxes = checklist.querySelectorAll(
    'input[type="checkbox"]'
  );

  function updateProgress() {
    const total = checkboxes.length;

    const completed = Array.from(checkboxes).filter(
      (checkbox) => checkbox.checked
    ).length;

    const percentage = (completed / total) * 100;

    progressText.textContent =
      `${completed} of ${total} done`;

    barFill.style.width = `${percentage}%`;
    barFill.style.transition = "width 0.3s ease";
  }

  checkboxes.forEach((checkbox) => {
    checkbox.addEventListener("change", updateProgress);
  });


 
  loadSettings();
  updateProgress();

  ruler.hidden = true;
  ruler.style.display = "none";

  console.log("Within Reach website is ready!");

});
