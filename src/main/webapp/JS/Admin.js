
let editCityId = null;
let editCategoryId = null;
let editLocationId = null;
let editPropertyId = null;

function showCitySection() {
    document.getElementById("citySection").style.display = "block";
    document.getElementById("dash").style.display = "none";
	document.getElementById("categorySection").style.display = "none";
	document.getElementById("locationSection").style.display = "none";
	document.getElementById("propertySection").style.display = "none";
    loadCities();
}

function closeCity() {
    document.getElementById("citySection").style.display = "none";
    document.getElementById("dash").style.display = "block";
    resetCityForm();
}


function saveCity() {
    const cityName = document.getElementById("cityName").value.trim();

    if (cityName === "") {
        alert("Please enter city name");
        return;
    }

    let url, body;

    if (editCityId === null) {
        url = "addCity";
        body = "name=" + encodeURIComponent(cityName);
    } else {
        url = "updateCity";
        body = "cid=" + editCityId + "&name=" + encodeURIComponent(cityName);
    }

    fetch(url, {
        method: "POST",
        headers: {
            "Content-Type": "application/x-www-form-urlencoded"
        },
        body: body
    })
    .then(res => res.text())
    .then(data => {
        if (data.trim() === "SUCCESS") {
            resetCityForm();
            loadCities(); 
        } else {
            alert("Operation failed");
        }
    })
    .catch(() => alert("Server error"));
}


function loadCities() {
    fetch("viewCity")
        .then(res => res.json())
        .then(list => {
            const tbody = document.getElementById("cityTableBody");
            tbody.innerHTML = "";

            if (!list || list.length === 0) {
                tbody.innerHTML = `
                    <tr>
                        <td colspan="3" class="text-center">
                            No cities available
                        </td>
                    </tr>`;
                return;
            }

            list.forEach((c, index) => {
                tbody.innerHTML += `
                    <tr>
                        <td>${index + 1}</td>
                        <td>${c.name}</td>
                        <td>
                            <button class="btn btn-sm btn-warning me-2 edit-btn"
                                data-id="${c.cid}"
                                data-name="${c.name}">
                                Edit
                            </button>
                            <button class="btn btn-sm btn-danger"
                                onclick="deleteCity(${c.cid})">
                                Delete
                            </button>
                        </td>
                    </tr>`;
            });
        })
        .catch(() => alert("Failed to load cities"));
}


document.addEventListener("click", function (e) {
    if (e.target.classList.contains("edit-btn")) {
        const cid = e.target.getAttribute("data-id");
        const name = e.target.getAttribute("data-name");
        editCity(cid, name);
    }
});

function editCity(cid, name) {
    editCityId = cid;
    document.getElementById("cityName").value = name;
    document.getElementById("cityFormTitle").innerText = "Update City";
}


function deleteCity(cid) {
    if (!confirm("Are you sure you want to delete this city?")) return;

    fetch("deleteCity", {
        method: "POST",
        headers: {
            "Content-Type": "application/x-www-form-urlencoded"
        },
        body: "cid=" + cid
    })
    .then(res => res.text())
    .then(data => {
        if (data.trim() === "SUCCESS") {
            loadCities();
        } else {
            alert("Delete failed");
        }
    })
    .catch(() => alert("Server error"));
}


function resetCityForm() {
    editCityId = null;
    document.getElementById("cityName").value = "";
    document.getElementById("cityFormTitle").innerText = "Add City";
}
document.addEventListener("DOMContentLoaded", attachSignupHandler);
function toggleUserMenu() {
    const menu = document.getElementById("userDropdown");
    menu.style.display = menu.style.display === "block" ? "none" : "block";
}

function toggleAdminMenu() {
    const menu = document.getElementById("adminDropdown");
    menu.style.display = menu.style.display === "block" ? "none" : "block";
}

document.addEventListener("click", function (e) {
    const wrapper = document.querySelector(".admin-menu-wrapper");
    const menu = document.getElementById("adminDropdown");

    if (menu && !wrapper.contains(e.target)) {
        menu.style.display = "none";
    }
});




/* OPEN / CLOSE */
function showCategorySection() {
	document.getElementById("categorySection").style.display = "block";
	   document.getElementById("dash").style.display = "none";
	document.getElementById("citySection").style.display = "none";
	document.getElementById("locationSection").style.display = "none";
	document.getElementById("propertySection").style.display = "none";
    loadCategories();
}

function closeCategory() {
    document.getElementById("categorySection").style.display = "none";
	document.getElementById("dash").style.display = "block";
    resetCategoryForm();
}

/* ADD / UPDATE */
function saveCategory() {
    const name = document.getElementById("catName").value.trim();

    if (name === "") {
        alert("Enter category name");
        return;
    }

    let action = editCategoryId === null ? "add" : "update";
    let body = `action=${action}&name=${encodeURIComponent(name)}`;

    if (editCategoryId !== null) {
        body += `&id=${editCategoryId}`;
    }

    fetch("category", {
        method: "POST",
        headers: { "Content-Type": "application/x-www-form-urlencoded" },
        body: body
    })
    .then(res => res.text())
    .then(data => {
        if (data.trim() === "SUCCESS") {
            resetCategoryForm();
            loadCategories();
        } else {
            alert("Operation failed");
        }
    });
}

/* VIEW ALL */
function loadCategories() {
    fetch("category")
        .then(res => res.json())
        .then(list => {
            const tbody = document.getElementById("categoryTableBody");
            tbody.innerHTML = "";

            if (list.length === 0) {
                tbody.innerHTML =
                    `<tr><td colspan="3" class="text-center">No categories</td></tr>`;
                return;
            }

            list.forEach((c, i) => {
                tbody.innerHTML += `
                <tr>
                    <td>${i + 1}</td>
                    <td>${c.name}</td>
                    <td>
                        <button class="btn btn-sm btn-warning"
                            onclick="editCategory(${c.id}, '${c.name}')">
                            Edit
                        </button>
                        <button class="btn btn-sm btn-danger"
                            onclick="deleteCategory(${c.id})">
                            Delete
                        </button>
                    </td>
                </tr>`;
            });
        });
}

/* EDIT */
function editCategory(id, name) {
    editCategoryId = id;
    document.getElementById("catName").value = name;
    document.getElementById("categoryFormTitle").innerText = "Update Category";
}

/* DELETE */
function deleteCategory(id) {
    if (!confirm("Delete this category?")) return;

    fetch("category", {
        method: "POST",
        headers: { "Content-Type": "application/x-www-form-urlencoded" },
        body: `action=delete&id=${id}`
    })
    .then(res => res.text())
    .then(data => {
        if (data.trim() === "SUCCESS") loadCategories();
        else alert("Delete failed");
    });
}

/* RESET */
function resetCategoryForm() {
    editCategoryId = null;
    document.getElementById("catName").value = "";
    document.getElementById("categoryFormTitle").innerText = "Add Category";
}



/*Location*/

/* ================== LOCATION MODULE ================== */


/* SHOW / CLOSE SECTION */
function showLocationSection() {
	document.getElementById("citySection").style.display = "none";
	   document.getElementById("dash").style.display = "none";
	document.getElementById("categorySection").style.display = "none";
	document.getElementById("locationSection").style.display = "block";
	document.getElementById("propertySection").style.display = "none";

    loadCityDropdown();   // 🔥 load cities
    loadLocations();
}

function closeLocation() {
    document.getElementById("locationSection").style.display = "none";
    document.getElementById("dash").style.display = "block";
    resetLocationForm();
}

/* LOAD CITY DROPDOWN */
function loadCityDropdown() {
    fetch("viewCity")
        .then(res => res.json())
        .then(list => {
            const select = document.getElementById("locationCity");
            select.innerHTML = `<option value="">-- Select City --</option>`;

            list.forEach(c => {
                select.innerHTML +=
                    `<option value="${c.name}">${c.name}</option>`;
            });
        })
        .catch(() => alert("Failed to load cities"));
}

/* ADD / UPDATE LOCATION */
function saveLocation() {
    const locName = document.getElementById("locName").value.trim();
    const cityName = document.getElementById("locationCity").value;

    if (locName === "" || cityName === "") {
        alert("Please enter location and select city");
        return;
    }

    let action = editLocationId === null ? "add" : "update";

    let body =
        `action=${action}` +
        `&locName=${encodeURIComponent(locName)}` +
        `&cityName=${encodeURIComponent(cityName)}`;

    if (editLocationId !== null) {
        body += `&id=${editLocationId}`;
    }

    fetch("location", {
        method: "POST",
        headers: { "Content-Type": "application/x-www-form-urlencoded" },
        body: body
    })
    .then(res => res.text())
    .then(data => {
        if (data.trim() === "SUCCESS") {
            resetLocationForm();
            loadLocations();
        } else {
            alert("Operation failed");
        }
    })
    .catch(() => alert("Server error"));
}

/* VIEW ALL LOCATIONS */
function loadLocations() {
    fetch("location")
        .then(res => res.json())
        .then(showLocationTable)
        .catch(() => alert("Failed to load locations"));
}

/* VIEW CITY WISE */
function loadLocationsByCity() {
    const city = document.getElementById("filterCity").value.trim();

    if (city === "") {
        loadLocations();
        return;
    }

    fetch("location?city=" + encodeURIComponent(city))
        .then(res => res.json())
        .then(showLocationTable);
}

/* RENDER TABLE */
function showLocationTable(list) {
    const tbody = document.getElementById("locationTableBody");
    tbody.innerHTML = "";

    if (!list || list.length === 0) {
        tbody.innerHTML =
            `<tr>
                <td colspan="4" class="text-center">
                    No locations found
                </td>
            </tr>`;
        return;
    }

    list.forEach((l, i) => {
        tbody.innerHTML += `
        <tr>
            <td>${l.name}</td>
            <td>${l.city}</td>
            <td>
                <button class="btn btn-sm btn-warning"
                    onclick="editLocation(${l.id}, '${l.name}', '${l.city}')">
                    Edit
                </button>
                <button class="btn btn-sm btn-danger"
                    onclick="deleteLocation(${l.id})">
                    Delete
                </button>
            </td>
        </tr>`;
    });
}

/* EDIT LOCATION */
function editLocation(id, name, city) {
    editLocationId = id;
    document.getElementById("locName").value = name;
    document.getElementById("locationCity").value = city;
    document.getElementById("locationFormTitle").innerText = "Update Location";
}

/* DELETE LOCATION */
function deleteLocation(id) {
    if (!confirm("Delete this location?")) return;

    fetch("location", {
        method: "POST",
        headers: { "Content-Type": "application/x-www-form-urlencoded" },
        body: `action=delete&id=${id}`
    })
    .then(res => res.text())
    .then(data => {
        if (data.trim() === "SUCCESS") {
            loadLocations();
        } else {
            alert("Delete failed");
        }
    });
}

/* RESET FORM */
function resetLocationForm() {
    editLocationId = null;
    document.getElementById("locName").value = "";
    document.getElementById("locationCity").value = "";
    document.getElementById("locationFormTitle").innerText = "Add Location";
}





/* ================= LOAD DROPDOWNS ================= */

function loadCitiesDropdown() {
    fetch("viewCity")
        .then(r => r.json())
        .then(list => {
            const city = document.getElementById("propCity");
            city.innerHTML = `<option value="">-- Select City --</option>`;
            list.forEach(c => {
                city.innerHTML += `<option value="${c.name}">${c.name}</option>`;
            });
        });
}

function loadLocationsByCity() {
    const city = document.getElementById("propCity").value;
    const loc = document.getElementById("propLocation");

    loc.innerHTML = `<option value="">-- Select Location --</option>`;
    if (city === "") return;

    fetch("location?city=" + encodeURIComponent(city))
        .then(r => r.json())
        .then(list => {
            list.forEach(l => {
                loc.innerHTML += `<option value="${l.name}">${l.name}</option>`;
            });
        });
}

function loadCategoriesDropdown() {
    fetch("category")
        .then(r => r.json())
        .then(list => {
            const cat = document.getElementById("propCategory");
            cat.innerHTML = `<option value="">-- Select Category --</option>`;
            list.forEach(c => {
                cat.innerHTML += `<option value="${c.id}">${c.name}</option>`;
            });
        });
}

/* ================= OPEN / CLOSE ================= */

function showPropertySection() {
	document.getElementById("citySection").style.display = "none";
	   document.getElementById("dash").style.display = "none";
	document.getElementById("categorySection").style.display = "none";
	document.getElementById("locationSection").style.display = "none";
	document.getElementById("propertySection").style.display = "block";

    loadCitiesDropdown();
    loadCategoriesDropdown();
    loadProperties();
}

function closeProperty() {
    document.getElementById("propertySection").style.display = "none";
    document.getElementById("dash").style.display = "block";
    resetProperty();
}

/* ================= ADD / UPDATE ================= */

function saveProperty() {

    const propName = document.getElementById("propName").value.trim();
    const address = document.getElementById("propAddress").value.trim();
    const city = document.getElementById("propCity").value;
    const location = document.getElementById("propLocation").value;
    const category = document.getElementById("propCategory").value;

    if (!propName || !city || !location || !category) {
        alert("Please fill all fields");
        return;
    }

    let action = editPropertyId ? "update" : "add";

    let body =
        `action=${action}&propName=${encodeURIComponent(propName)}` +
        `&address=${encodeURIComponent(address)}` +
        `&city=${encodeURIComponent(city)}` +
        `&location=${encodeURIComponent(location)}` +
        `&catid=${category}`;

    if (editPropertyId) body += `&id=${editPropertyId}`;

    fetch("property", {
        method: "POST",
        headers: { "Content-Type": "application/x-www-form-urlencoded" },
        body
    })
    .then(r => r.text())
    .then(t => {
        if (t === "SUCCESS") {
            resetProperty();
            loadProperties();
        } else {
            alert("Operation failed");
        }
    });
}

/* ================= VIEW ================= */

function loadProperties() {
    fetch("property")
        .then(r => r.json())
        .then(list => {
            const tb = document.getElementById("propertyTable");
            tb.innerHTML = "";

            if (list.length === 0) {
                tb.innerHTML =
                    `<tr><td colspan="5" class="text-center">No properties</td></tr>`;
                return;
            }

            list.forEach(p => {
                tb.innerHTML += `
                <tr>
                    <td>${p.name}</td>
                    <td>${p.city}</td>
                    <td>${p.location}</td>
                    <td>${p.category}</td>
                    <td>
                        <button class="btn btn-warning btn-sm"
						onclick="editProperty(${p.id}, '${p.name}', '${p.city}',
						                      '${p.location}', '${p.category}')"

                            Edit
                        </button>
                        <button class="btn btn-danger btn-sm"
                            onclick="deleteProperty(${p.id})">
                            Delete
                        </button>
                    </td>
                </tr>`;
            });
        });
}


function editProperty(id, name, city, location, catid) {
    editPropertyId = id;

    document.getElementById("propName").value = name;
    document.getElementById("propCity").value = city;

    loadLocationsByCity();
    setTimeout(() => {
        document.getElementById("propLocation").value = location;
    }, 300);

    document.getElementById("propCategory").value = catid;
}


function deleteProperty(id) {
    if (!confirm("Delete this property?")) return;

    fetch("property", {
        method: "POST",
        headers: { "Content-Type": "application/x-www-form-urlencoded" },
        body: `action=delete&id=${id}`
    })
    .then(r => r.text())
    .then(t => {
        if (t === "SUCCESS") loadProperties();
    });
}


function resetProperty() {
    editPropertyId = null;
    propName.value = "";
    propAddress.value = "";
    propCity.value = "";
    propLocation.innerHTML = `<option value="">-- Select Location --</option>`;
    propCategory.value = "";
}
