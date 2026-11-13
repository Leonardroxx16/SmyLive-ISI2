(() => {
    const shell = document.querySelector("[data-portal]");
    if (!shell) return;
    const role = shell.querySelector("[data-portal-role]");
    const avatar = shell.querySelector("[data-portal-avatar]");
    const sidebarToggle = shell.querySelector("[data-sidebar-toggle]");
    const inspector = document.getElementById("portal-inspector");
    const profiles = {
        clinica: ["OD", "agenda", "historias", "plan", "derivaciones", "horarios"],
        admision: ["RE", "agenda", "historias", "horarios", "derivaciones"],
        caja: ["CA", "caja", "agenda"],
        logistica: ["LO", "inventario"],
        paciente: ["PA", "agenda"],
        inspector: ["IN"],
    };

    function showRole(key, openInspector = false) {
        const [initials, ...priorities] = profiles[key];
        avatar.textContent = initials;
        avatar.title = role.options[role.selectedIndex].text;
        avatar.setAttribute("aria-label", avatar.title);
        const modules = [...shell.querySelectorAll("[data-module]")];
        const nav = modules[0].parentElement;
        const canonical = ["inicio", "agenda", "historias", "plan", "derivaciones", "horarios", "caja", "inventario"];
        ["inicio", ...priorities, ...canonical.filter((module) => module !== "inicio" && !priorities.includes(module))]
            .forEach((module) => nav.append(modules.find((link) => link.dataset.module === module)));
        if (openInspector && key === "inspector") inspector.showModal();
    }

    try {
        const saved = sessionStorage.getItem("smylive.portal.role");
        if (Object.hasOwn(profiles, saved)) role.value = saved;
    } catch {
        // El selector sigue disponible si el navegador bloquea el almacenamiento.
    }
    showRole(role.value);
    role.addEventListener("change", () => {
        try {
            sessionStorage.setItem("smylive.portal.role", role.value);
        } catch {
            // El rol se aplica durante esta visita.
        }
        showRole(role.value, true);
    });
    document.querySelectorAll("[data-portal-dialog]").forEach((trigger) => {
        trigger.addEventListener("click", () => document.getElementById(trigger.dataset.portalDialog).showModal());
    });
    function toggleSidebar(open) {
        shell.toggleAttribute("data-sidebar-open", open);
        sidebarToggle.setAttribute("aria-expanded", String(open));
        sidebarToggle.setAttribute("aria-label", open ? "Cerrar módulos" : "Abrir módulos");
        if (open) shell.querySelector(".portal-modules a").focus();
    }
    sidebarToggle.addEventListener("click", () => toggleSidebar(!shell.hasAttribute("data-sidebar-open")));
    document.addEventListener("keydown", (event) => {
        if (event.key === "Escape" && shell.hasAttribute("data-sidebar-open")) {
            toggleSidebar(false);
            sidebarToggle.focus();
        }
    });
    shell.querySelector("[aria-current=step]")?.scrollIntoView({block: "nearest", inline: "nearest"});
})();
