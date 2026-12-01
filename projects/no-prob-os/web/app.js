const output = document.getElementById("output");

document.querySelectorAll("button").forEach(button => {
  button.addEventListener("click", () => {
    const action = button.dataset.action;

    if (action === "theme") {
      document.body.classList.toggle("light");
      output.innerHTML = "<h2>System console</h2><p>Theme changed.</p>";
    }

    if (action === "info") {
      output.innerHTML = "<h2>Device info</h2><p>Browser: " +
        navigator.userAgent.replace(/</g, "&lt;") +
        "</p><p>Platform: Web Beta</p>";
    }

    if (action === "terminal") {
      output.innerHTML = "<h2>Terminal</h2><p>NO PROB OS demo terminal.</p><p>Available command: help</p><p>help — show available commands</p><p>version — show beta version</p><p>status — show system status</p>";
    }
  });
});

if ("serviceWorker" in navigator) {
  navigator.serviceWorker.register("./sw.js").catch(() => {});
}
