const filter = document.getElementById("offers-filter");

if (filter) {
    const search = document.getElementById("offers-search");
    const count = document.getElementById("offers-count");
    const offers = [...document.querySelectorAll(".offer")];

    const filterOffers = () => {
        const phrase = search.value.trim().toLowerCase();
        offers.forEach(offer => {
            const title = offer.querySelector(".offer-title").textContent;
            const company = offer.querySelector(".offer-company").textContent;
            offer.hidden = !`${title} ${company}`.toLowerCase().includes(phrase);
        });
        count.textContent = offers.filter(offer => !offer.hidden).length;
    };

    filter.hidden = false;
    search.addEventListener("input", filterOffers);
    filterOffers();
}
