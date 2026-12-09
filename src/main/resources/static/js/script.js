
console.log("MealRush frontend loaded successfully!");

document.addEventListener("DOMContentLoaded", () => {
    const cartButton = document.querySelector(".cart-btn");

    cartButton.addEventListener("click", () => {
        alert("Welcome to MealRush! Your cart is coming soon.");
    });
});

