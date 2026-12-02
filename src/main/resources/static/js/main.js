(function () {
    "use strict";

    var menu = document.querySelector(".menu");
    var menuLinks = document.querySelectorAll(".menu-links a");

    // Secciones que tienen acceso en el menú, identificadas por su nombre interno
    var sectionNames = ["about", "services", "properties", "contact"];
    var sections = sectionNames
        .map(function (name) { return document.getElementById(name); })
        .filter(Boolean);

    function setActiveLink(name) {
        menuLinks.forEach(function (link) {
            var isActive = link.getAttribute("href") === "#" + name;
            link.classList.toggle("is-active", isActive);
            if (isActive) {
                link.setAttribute("aria-current", "true");
            } else {
                link.removeAttribute("aria-current");
            }
        });
    }

    // 1) Sección activa: se considera activa la que cruza una franja
    //    cercana a la parte alta de la pantalla, debajo del menú.
    if ("IntersectionObserver" in window && sections.length) {
        var observer = new IntersectionObserver(
            function (entries) {
                entries.forEach(function (entry) {
                    if (entry.isIntersecting) {
                        setActiveLink(entry.target.id);
                    }
                });
            },
            { rootMargin: "-30% 0px -60% 0px", threshold: 0 }
        );

        sections.forEach(function (section) { observer.observe(section); });
    }

    // Arriba de todo (home) no hay ningún acceso marcado
    function clearActiveAtTop() {
        if (window.scrollY < 120) {
            setActiveLink("");
        }
    }

    // 2) Línea bajo el menú al bajar
    function updateMenuLine() {
        menu.classList.toggle("is-scrolled", window.scrollY > 10);
    }

    window.addEventListener(
        "scroll",
        function () {
            updateMenuLine();
            clearActiveAtTop();
        },
        { passive: true }
    );

    updateMenuLine();
})();