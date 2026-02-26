
window.addEventListener("load", function () {
    setTimeout(function () {
        const modal = document.getElementById("loginModal");
        const user  = document.getElementById("usern");

        if (modal) {
            modal.style.display = "flex";
        }
        if (user) {
            user.focus();
        }
    }, 4000); 
});
function openLogin() {
    const modal = document.getElementById("loginModal");
    const form  = document.getElementById("loginForm");
    const msg   = document.getElementById("loginMsg");
    const user  = document.getElementById("usern");

    if (form) form.reset();
    if (msg) msg.innerText = "";

    modal.style.display = "flex";
    if (user) user.focus();
}

function closeLogin() {
    document.getElementById("loginModal").style.display = "none";
}

document.addEventListener("DOMContentLoaded", function () {

    const loginForm = document.getElementById("loginForm");
    if (!loginForm) return;

    loginForm.addEventListener("submit", function (e) {
        e.preventDefault();

        fetch("finalLogin", {
            method: "POST",
            body: new FormData(loginForm)
        })
        .then(res => res.text())
        .then(data => {
            data = data.trim();

            if (data === "ADMIN") {
                window.location.href = "admin";
            }
            else if (data === "USER") {
                window.location.href = "user";
            }
            else {
                const msg  = document.getElementById("loginMsg");
                const user = document.getElementById("usern");

                if (msg) msg.innerText = "Invalid username or password";
                loginForm.reset();
                if (user) user.focus();
            }
        })
        .catch(() => {
            document.getElementById("loginMsg").innerText = "Server error";
        });
    });
});




function openSignup() {
    const modal = document.getElementById("signupModal");
    resetSignupForm();                 
    modal.style.display = "flex";
}

function closeSignup() {
    document.getElementById("signupModal").style.display = "none";
}

function resetSignupForm() {
    const oldForm = document.getElementById("signupForm");
    if (!oldForm) return;

    const newForm = oldForm.cloneNode(true);   
    oldForm.parentNode.replaceChild(newForm, oldForm);

    attachSignupHandler(); 
}

function attachSignupHandler() {

    const signupForm = document.getElementById("signupForm");
    if (!signupForm) return;

    let submitting = false;

    signupForm.addEventListener("submit", function (e) {
        e.preventDefault();

        if (submitting) return;
        submitting = true;

        fetch("reg", {
            method: "POST",
            body: new FormData(signupForm)
        })
        .then(res => res.text())
        .then(data => {
            submitting = false;
            data = data.trim();

            resetSignupForm(); 

            if (data === "SUCCESS") {
                closeSignup();
                openLogin();
            }
            else if (data === "EXISTS") {
                alert("User already exists, please login");
                closeSignup();
                openLogin();
            }
            else {
                alert("Account creation failed");
            }
        })
        .catch(() => {
            submitting = false;
            resetSignupForm();
            alert("Server error");
        });
    });
}

document.addEventListener("DOMContentLoaded", attachSignupHandler);
function toggleUserMenu() {
    const menu = document.getElementById("userDropdown");
    menu.style.display = menu.style.display === "block" ? "none" : "block";
}

document.addEventListener("click", function (e) {
    const wrapper = document.querySelector(".user-menu-wrapper");
    const menu = document.getElementById("userDropdown");

    if (!wrapper.contains(e.target)) {
        menu.style.display = "none";
    }
});



window.onload = () => {
    loadCities();
    loadCategories();
};

/* -------- DROPDOWNS -------- */

function loadCities() {
    fetch("property?dropdown=city")
        .then(r => r.json())
        .then(list => {
            const city = document.getElementById("city");
            city.innerHTML = `<option value="">Select City</option>`;
            list.forEach(c => city.innerHTML += `<option value="${c}">${c}</option>`);
        });
}

function loadLocations() {
    const city = document.getElementById("city").value;
    if (!city) return;

    fetch(`property?dropdown=location&city=${city}`)
        .then(r => r.json())
        .then(list => {
            const loc = document.getElementById("location");
            loc.innerHTML = `<option value="">Select Location</option>`;
            list.forEach(l => loc.innerHTML += `<option value="${l}">${l}</option>`);
        });
}

function loadCategories() {
    fetch("property?dropdown=category")
        .then(r => r.json())
        .then(list => {
            const cat = document.getElementById("category");
            cat.innerHTML = `<option value="">Select Category</option>`;
            list.forEach(c => {
                cat.innerHTML += `<option value="${c.name}">${c.name}</option>`;
            });
        });
}

/* -------- SEARCH PROPERTY -------- */

function searchProperty() {

    const city = document.getElementById("city").value;
    const location = document.getElementById("location").value;
    const category = document.getElementById("category").value;

    if (!city || !location || !category) {
        alert("Please select all fields");
        return;
    }

    fetch(`searchProperty?city=${city}&location=${location}&category=${category}`)
        .then(r => r.json())
        .then(list => {

            let html = "";

            if (list.length === 0) {
                html = `<p class="text-danger text-center">No properties found</p>`;
            }

            list.forEach(p => {
                html += `
                <div class="card mb-3 shadow-sm">
                    <div class="card-body">
                        <h5 class="text-danger">${p.name}</h5>
                        <p>${p.address}</p>
                        <p><b>${p.city}</b>, ${p.location}</p>
                        <p>Category: ${p.category}</p>

                        <div class="bg-light p-3 rounded">
                            <p><b>Owner:</b> ${p.ownerName}</p>
                            <p><b>Email:</b> ${p.ownerEmail}</p>
                            <p><b>Contact:</b> ${p.ownerContact}</p>
                        </div>
                    </div>
                </div>`;
            });

            document.getElementById("result").innerHTML = html;
        });
}


function loadPropertiesDropdown() {

    const city = document.getElementById("propCity").value;
    const location = document.getElementById("propLocation").value;
    const category = document.getElementById("propCategory").value;

    if (!city || !location || !category) return;

    fetch(`property?city=${city}&location=${location}&category=${category}`)
        .then(r => r.json())
        .then(list => {

            const prop = document.getElementById("propSelect");
            prop.innerHTML = `<option value="">-- Select Property --</option>`;

            list.forEach(p => {
                prop.innerHTML += `
                    <option value="${p.id}">
                        ${p.name}
                    </option>`;
            });
        });
}
function loadOwnerDetails() {

    const propId = document.getElementById("propSelect").value;
    if (!propId) return;

    fetch(`property?owner=true&id=${propId}`)
        .then(r => r.json())
        .then(o => {

            document.getElementById("ownerName").innerText = o.name;
            document.getElementById("ownerEmail").innerText = o.email;
            document.getElementById("ownerContact").innerText = o.contact;

            document.getElementById("ownerBox").classList.remove("d-none");
        });
}


