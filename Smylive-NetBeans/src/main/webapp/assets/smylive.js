document.addEventListener("click", (event) => {
    if (event.target.matches("[data-local-radio]")) {
        const group = event.target.dataset.localRadio;
        event.target.closest("fieldset").querySelectorAll("[data-local-radio]").forEach((radio) => {
            if (radio !== event.target && radio.dataset.localRadio === group) radio.checked = false;
        });
    }
    const button = event.target.closest("button[data-ui]");
    if (!button) return;
    const action = button.dataset.ui;
    if (action === "print") {
        window.print();
    } else if (action === "remove") {
        button.closest("tr")?.remove();
    } else if (action === "detallePlan") {
        const body = button.closest("form")?.querySelector("tbody[data-editable]");
        const source = body?.firstElementChild;
        if (!source) return;
        const row = source.cloneNode(true);
        row.querySelectorAll("input, select, textarea").forEach((control) => {
            control.removeAttribute("id");
            if (control.type === "checkbox") control.checked = false;
            else control.value = "";
        });
        body.append(row);
    } else if (action === "tooth") {
        const selected = button.getAttribute("aria-pressed") === "true";
        const grid = button.closest(".teeth");
        const field = button.closest("form")?.querySelector("[name=piezaDental]");
        if (field) {
            grid.querySelectorAll("[data-ui=tooth]").forEach((tooth) => tooth.setAttribute("aria-pressed", "false"));
            field.value = selected ? "" : button.value;
        }
        button.setAttribute("aria-pressed", String(!selected));
    } else if (action === "odontograma") {
        button.closest("form")?.querySelector("[data-ui=tooth]")?.focus();
    } else if (action === "tab") {
        const container = button.closest(".tabs");
        container.querySelectorAll("[role=tab]").forEach((tab) => tab.setAttribute("aria-selected", String(tab === button)));
        container.parentElement.querySelectorAll("[role=tabpanel]").forEach((panel) => {
            panel.hidden = panel.id !== button.getAttribute("aria-controls");
        });
    }
});
