setTimeout(() => {
    document.body.classList.add("fade-out");
    setTimeout(() => {
        window.location.href = "registro.jsp";
    }, 600);
}, 2000);
