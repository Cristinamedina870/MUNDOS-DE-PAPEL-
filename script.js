let currentIndex = 0;

function moveSlide() {
    const slides = document.querySelectorAll('.carrusel-slide img');
    const totalSlides = slides.length;
    
    currentIndex++;

    if (currentIndex >= totalSlides) {
        currentIndex = 0;
    }

    // Mover el carrusel
    document.querySelector('.carrusel-slide').style.transform = `translateX(-${currentIndex * 100}%)`;
}

// Cambiar imagen cada 3 segundos (3000 ms)
setInterval(moveSlide, 3000);  // 3000ms = 3 segundos
