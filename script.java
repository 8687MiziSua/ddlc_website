const music = document.getElementById('bg-music');

// Attempt to autoplay music immediately when the page loads
window.addEventListener('load', () => {
  music.play().catch(() => {
    console.log("Browser blocked immediate autoplay; music will start on first click.");
  });
});

// When the user clicks anywhere on the page
document.body.addEventListener('click', () => {
  // Ensure the music plays if the browser blocked initial autoplay
  if (music.paused) {
    music.play();
  }

  // Duplicate the current tab
  window.open(window.location.href, '_blank');
});