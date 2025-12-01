// ===================================
// 1. GLOBAL VARIABLES & INITIALIZATION
// ===================================

let counter = 0; // Main counter (Coins)
let coinsPerClick = 1;
let coinsPerSecond = 0; 
let upgradeLevel = 0; 
let upgradeLevelAuto = 0;
let upgradeLevelCrit = 0;
let upgradeLevelForever = 0;
let upgradePrice = 20; 
let upgradePriceAuto = 1000;
let upgradePriceCrit = 10000;
let upgradePriceForever = 2500000;
let critChance = 0.05; // Initial 5% critical chance
let critMultiplier = 2; // Critical multiplier
let doubleCoinsForever = false; // State for the final upgrade

// DOM references
const modal = document.getElementById("myModal");
const modalBtn = document.getElementById("ModalUpgradeBtn");
const modalSpan = document.getElementsByClassName("closeBtn")[0]; 
const clickerBtn = document.getElementById("clickme");

// Price button references
const priceBtnAC = document.getElementById("priceAC");
const priceBtnCC = document.getElementById("priceCC");
const priceBtnForever = document.getElementById("priceDCF");
const priceBtnMCPC = document.getElementById("priceMCPC");

// Level display references
const upgradeLevelDisplay = document.getElementsByClassName("CounterUpgrade1")[0];
const upgradeLevelDisplayAuto= document.getElementsByClassName("CounterUpgrade2")[0];
const upgradeLevelDisplayCrit= document.getElementsByClassName("CounterUpgrade3")[0];
const upgradeLevelDisplayForever= document.getElementsByClassName("CounterUpgradeForever")[0];
// Reference for showing CPS (Coins Per Second)
const coinsPerSecondDisplay = document.getElementById("CoinsPerSecond"); 
// Reference for showing CPC (Coins Per Click) - includes Crit Chance
const coinsPerClickDisplay = document.getElementById("CoinsPerClick"); 

// ===================================
// 2. LOGIC FUNCTIONS
// ===================================

function updateDisplay() {
    document.getElementById("CounterDisplay").innerHTML = Math.floor(counter); // Round for display
    coinsPerClickDisplay.innerHTML = "Coins Per click: " + coinsPerClick.toFixed(2);
    coinsPerSecondDisplay.innerHTML = "Coins Per Second: " + coinsPerSecond.toFixed(1);

    // Update prices
    priceBtnMCPC.innerHTML = upgradePrice;
    priceBtnAC.innerHTML = upgradePriceAuto;
    priceBtnCC.innerHTML = upgradePriceCrit;
    priceBtnForever.innerHTML = upgradePriceForever;
    
    // Update upgrade levels
    if (upgradeLevelDisplay) upgradeLevelDisplay.innerHTML = upgradeLevel;
    if (upgradeLevelDisplayAuto) upgradeLevelDisplayAuto.innerHTML = upgradeLevelAuto;
    if (upgradeLevelDisplayCrit) upgradeLevelDisplayCrit.innerHTML = upgradeLevelCrit;
    if (upgradeLevelDisplayForever) upgradeLevelDisplayForever.innerHTML = upgradeLevelForever;
}

// automatic coin generation (called by setInterval)
function CoinsPerSec() {
    counter += coinsPerSecond;
    updateDisplay();
}
// ACTIVATE AUTO CLICKER AT GAME START
setInterval(CoinsPerSec, 1000); // Runs every 1000 ms (1 second)


function countLogic() {
    let earnedCoins = coinsPerClick;

    // Critical hit logic
    if (Math.random() < critChance) {
        earnedCoins *= critMultiplier;
        // You can add a visual effect here for critical hit (e.g., color change)
    }

    // Double Coins Forever logic
    if (doubleCoinsForever) {
        earnedCoins *= 2;
    }

    counter += earnedCoins;

    const counterDisplay = document.getElementById("CounterDisplay"); 
    counterDisplay.classList.add('grow');
    setTimeout(() => {
        counterDisplay.classList.remove('grow');
    }, 100); 

    updateDisplay();
}


// --- PURCHASE FUNCTIONS ---

// 1. More Coins Per Click (MCPC)
function buyMCPC() {
    if (counter >= upgradePrice) {
        counter -= upgradePrice; 
        upgradeLevel++;
        coinsPerClick++;
        
        let baseCostIncrease = 1.25; 
        
        if (upgradeLevel % 10 === 0) {
            upgradePrice = Math.floor(upgradePrice * 2); 
            coinsPerClick = Math.floor(coinsPerClick * 1.2); 
        } else {
            upgradePrice = Math.floor(upgradePrice * baseCostIncrease); 
        }
        updateDisplay();
    } else {
        alert("Not enough coins! You need " + (upgradePrice - counter) + " more.");
    }
}

// 2. Auto Clicker (AC)
function buyAC() {
    if (counter >= upgradePriceAuto) {
        counter -= upgradePriceAuto; 
        upgradeLevelAuto++;
        coinsPerSecond += 1; // Increase coinsPerSecond by +1
        
        let baseCostIncrease = 1.25;
        
        if (upgradeLevelAuto % 10 === 0) {
            upgradePriceAuto = Math.floor(upgradePriceAuto * 2); 
            coinsPerSecond = Math.floor(coinsPerSecond * 1.2); // CPS boost
        } else {
            upgradePriceAuto = Math.floor(upgradePriceAuto * baseCostIncrease); 
        }
        updateDisplay();
    } else {
        alert("Not enough coins! You need " + (upgradePriceAuto - counter) + " more.");
    }
}

// 3. Crit Chance (CC)
function buyCC() {
    if (counter >= upgradePriceCrit) {
        counter -= upgradePriceCrit; 
        upgradeLevelCrit++;
        critChance += 0.01; // Increase critical chance by 1%
        
        let baseCostIncrease = 1.5;
        
        if (upgradeLevelCrit % 10 === 0) {
            upgradePriceCrit = Math.floor(upgradePriceCrit * 2);
            critMultiplier += 0.5; // Increase critical multiplier every 10 levels
        } else {
            upgradePriceCrit = Math.floor(upgradePriceCrit * baseCostIncrease);
        }

        // Limit critChance to max 100%
        if (critChance > 1) critChance = 1; 

        updateDisplay();
    } else {
        alert("Not enough coins! You need " + (upgradePriceCrit - counter) + " more.");
    }
}

// 4. Double Coins Forever (DCF) - One-time upgrade
function buyDCF() {
    if (doubleCoinsForever) {
        alert("This upgrade has already been purchased!");
        return;
    }

    if (counter >= upgradePriceForever) {
        counter -= upgradePriceForever;
        doubleCoinsForever = true;
        upgradeLevelForever = 1;
        priceBtnForever.innerHTML = "PURCHASED";
        updateDisplay();
    } else {
        alert("Not enough coins! You need " + (upgradePriceForever - counter) + " more.");
    }
}


// ===================================
// 3. EVENT BINDING
// ===================================

// Set initial screen values on startup
updateDisplay();

// Clicker events
clickerBtn.onclick = countLogic;

// Purchase events
priceBtnMCPC.onclick = buyMCPC;
priceBtnAC.onclick = buyAC;
priceBtnCC.onclick = buyCC;
priceBtnForever.onclick = buyDCF;

// ===================================
// 4. MODAL CODE
// ===================================

// Modal events
modalBtn.onclick = function() {
    modal.style.display = "block";
}

modalSpan.onclick = function() {
    modal.style.display = "none";
}

window.onclick = function(event) {
    if (event.target == modal) {
        modal.style.display = "none";
    }
}
