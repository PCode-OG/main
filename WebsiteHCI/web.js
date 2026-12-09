
"use strict";

document.addEventListener("DOMContentLoaded", () => {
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

  const commonForm = document.getElementById("form-common");
  const goodForm = document.getElementById("form-good");
  const goodEmail = document.getElementById("g-email");
  const errorMessage = document.getElementById("g-error");
  const successMessage = document.getElementById("g-ok");

  const checklist = document.getElementById("checklist");
  const progressText = document.getElementById("progress-text");
  const barFill = document.getElementById("bar-fill");

  function getSelectedTheme() {
    return document.querySelector('input[name="theme"]:checked');
  }

  function saveSettings() {
    const selectedTheme = getSelectedTheme();

    const settings = {
      size: sizeInput ? sizeInput.value : "100",
      theme: selectedTheme ? selectedTheme.value : "light",
      roomy: roomyInput ? roomyInput.checked : false
    };

    try {
      localStorage.setItem("accessibilitySettings", JSON.stringify(settings));
    } catch (error) {
      console.warn("Unable to save settings.", error);
    }
  }

  function changeTextSize() {
    if (!sizeInput || !sizeOutput) return;

    const size = Number(sizeInput.value);
    root.style.fontSize = `${size}%`;
    sizeOutput.textContent = `${size}%`;
    saveSettings();
  }

  function changeTheme() {
    const selectedTheme = getSelectedTheme();
    if (!selectedTheme) return;

    root.dataset.theme = selectedTheme.value;
    saveSettings();
  }

  function changeSpacing() {
    if (!roomyInput) return;

    root.dataset.spacing = roomyInput.checked ? "roomy" : "standard";
    saveSettings();
  }

  function moveReadingGuide(y) {
    if (!rulerToggle || !ruler || !rulerToggle.checked) return;

    ruler.hidden = false;
    ruler.style.display = "block";
    ruler.style.position = "fixed";
    ruler.style.left = "0";
    ruler.style.width = "100%";
    ruler.style.height = "2.5rem";
    ruler.style.top = `${Math.max(0, Math.min(y - 20, window.innerHeight - 40))}px`;
    ruler.style.pointerEvents = "none";
    ruler.style.zIndex = "9999";
    ruler.style.background = "transparent";
    ruler.style.boxShadow = "0 0 0 9999px rgba(0, 0, 0, 0.35)";
  }

  function toggleReadingGuide() {
    if (!rulerToggle || !ruler) return;

    if (rulerToggle.checked) {
      ruler.hidden = false;
      moveReadingGuide(window.innerHeight / 2);
    } else {
      ruler.hidden = true;
      ruler.style.display = "none";
    }

    saveSettings();
  }

  function loadSettings() {
    try {
      const saved = localStorage.getItem("accessibilitySettings");
      if (!saved) return;

      const settings = JSON.parse(saved);

      if (sizeInput && settings.size) {
        sizeInput.value = settings.size;
        root.style.fontSize = `${Number(settings.size)}%`;
        if (sizeOutput) sizeOutput.textContent = `${settings.size}%`;
      }

      if (settings.theme) {
        const themeInput = document.getElementById(`t-${settings.theme}`);
        if (themeInput) {
          themeInput.checked = true;
          root.dataset.theme = settings.theme;
        }
      }

      if (roomyInput && typeof settings.roomy === "boolean") {
        roomyInput.checked = settings.roomy;
        root.dataset.spacing = settings.roomy ? "roomy" : "standard";
      }
    } catch (error) {
      console.warn("Unable to load settings.", error);
    }
  }

  if (sizeInput) {
    sizeInput.addEventListener("input", changeTextSize);
  }

  themeInputs.forEach((input) => {
    input.addEventListener("change", changeTheme);
  });

  if (roomyInput) {
    roomyInput.addEventListener("change", changeSpacing);
  }

  if (rulerToggle) {
    rulerToggle.addEventListener("change", toggleReadingGuide);
  }

  document.addEventListener("pointermove", (event) => {
    moveReadingGuide(event.clientY);
  });

  document.addEventListener("focusin", (event) => {
    if (!rulerToggle || !rulerToggle.checked) return;

    const target = event.target;
    if (!target || typeof target.getBoundingClientRect !== "function") return;

    const position = target.getBoundingClientRect();
    moveReadingGuide(position.top + position.height / 2);
  });

  document.addEventListener("keydown", (event) => {
    if (event.key === "Escape" && rulerToggle && rulerToggle.checked) {
      rulerToggle.checked = false;
      toggleReadingGuide();
    }
  });

  if (listenButton && intro && status) {
    listenButton.addEventListener("click", () => {
      if (!("speechSynthesis" in window)) {
        status.textContent = "Sorry, your browser does not support text-to-speech.";
        return;
      }

      if (window.speechSynthesis.speaking) {
        window.speechSynthesis.cancel();
        listenButton.textContent = "Listen to the introduction";
        status.textContent = "Reading stopped.";
        return;
      }

      const speech = new SpeechSynthesisUtterance(intro.textContent);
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
  }

  if (resetButton) {
    resetButton.addEventListener("click", () => {
      if ("speechSynthesis" in window) {
        window.speechSynthesis.cancel();
      }

      if (sizeInput) sizeInput.value = "100";

      const lightTheme = document.getElementById("t-light");
      if (lightTheme) lightTheme.checked = true;

      if (roomyInput) roomyInput.checked = false;
      if (rulerToggle) rulerToggle.checked = false;

      root.style.fontSize = "100%";
      root.dataset.theme = "light";
      root.dataset.spacing = "standard";

      if (sizeOutput) sizeOutput.textContent = "100%";

      if (ruler) {
        ruler.hidden = true;
        ruler.style.display = "none";
      }

      if (listenButton) {
        listenButton.textContent = "Listen to the introduction";
      }

      if (status) {
        status.textContent = "All settings have been reset.";
      }

      try {
        localStorage.removeItem("accessibilitySettings");
      } catch (error) {
        console.warn("Unable to clear settings.", error);
      }
    });
  }

  if (commonForm) {
    commonForm.addEventListener("submit", (event) => {
      event.preventDefault();
      if (status) {
        status.textContent = "Your email is valid. This demo does not send emails.";
      }
    });
  }

  if (goodEmail && errorMessage && successMessage) {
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
  }

  if (goodForm && errorMessage && successMessage) {
    goodForm.addEventListener("submit", (event) => {
      event.preventDefault();
      errorMessage.hidden = true;
      successMessage.hidden = false;

      const successText = successMessage.querySelector("span:last-child");
      if (successText) {
        successText.textContent = "Your email is valid. This demo does not send emails.";
      }
    });
  }

  function updateProgress() {
    if (!checklist || !progressText || !barFill) return;

    const checkboxes = checklist.querySelectorAll('input[type="checkbox"]');
    const total = checkboxes.length;
    const completed = Array.from(checkboxes).filter((checkbox) => checkbox.checked).length;
    const percentage = total ? (completed / total) * 100 : 0;

    progressText.textContent = `${completed} of ${total} done`;
    barFill.style.width = `${percentage}%`;
    barFill.style.transition = "width 0.3s ease";
  }

  if (checklist) {
    checklist.querySelectorAll('input[type="checkbox"]').forEach((checkbox) => {
      checkbox.addEventListener("change", updateProgress);
    });
  }

  loadSettings();
  updateProgress();

  if (ruler) {
    ruler.hidden = true;
    ruler.style.display = "none";
  }

  if (typeof ScrollReveal !== "undefined") {
    const sr = ScrollReveal({
      distance: "50px",
      duration: 1000,
      delay: 200,
      easing: "ease-in-out",
      reset: false,
      mobile: true
    });

    sr.reveal("h1, h2", {
      origin: "top",
      interval: 150
    });

    sr.reveal(".lead, .intro", {
      origin: "bottom",
      interval: 150
    });

    sr.reveal(".need, .specimen", {
      origin: "bottom",
      interval: 200
    });

    sr.reveal(".checklist li", {
      origin: "left",
      interval: 100
    });

    sr.reveal(".links li", {
      origin: "bottom",
      interval: 150
    });

    sr.reveal(".habits article", {
      origin: "right",
      interval: 150
    });

    sr.reveal(".panel", {
      origin: "bottom",
      distance: "60px",
      duration: 1000,
      delay: 200
    });

    sr.reveal(".panel h2", {
      origin: "top",
      interval: 150
    });

    sr.reveal(".panel p", {
      origin: "bottom",
      interval: 150
    });

    sr.reveal(".panel fieldset", {
      origin: "left",
      delay: 300
    });

    sr.reveal(".panel label.switch", {
      origin: "right",
      interval: 200
    });

    sr.reveal(".panel button", {
      origin: "bottom",
      interval: 200
    });

    console.log("ScrollReveal is working!");
  } else {
    console.warn("ScrollReveal library was not loaded.");
  }

  console.log("Within Reach website is ready!");
});
