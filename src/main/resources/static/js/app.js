const dialog = document.querySelector("#expense-dialog");

document.querySelectorAll("[data-open-expense]").forEach((button) => {
    button.addEventListener("click", () => dialog.showModal());
});

document.querySelectorAll("[data-close-expense]").forEach((button) => {
    button.addEventListener("click", () => dialog.close());
});

dialog.addEventListener("click", (event) => {
    if (event.target === dialog) dialog.close();
});

if (document.documentElement.dataset.showForm === "true") {
    dialog.showModal();
}

const search = document.querySelector("#expense-search");
const rows = [...document.querySelectorAll(".expense-row")];
const noResults = document.querySelector("#no-results");

search.addEventListener("input", () => {
    const query = search.value.trim().toLowerCase();
    let visibleCount = 0;

    rows.forEach((row) => {
        const matches = row.textContent.toLowerCase().includes(query);
        row.hidden = !matches;
        if (matches) visibleCount += 1;
    });

    noResults.hidden = visibleCount > 0 || query.length === 0;
});
