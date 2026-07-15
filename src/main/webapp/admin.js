/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/JavaScript.js to edit this template
 */

function showAlert(message, type = "success") {

    const alertContainer = document.getElementById("alertContainer");

    if(!alertContainer){
        alert(message); 
        return;
    }

    const alert = document.createElement("div");
    alert.className = `alert alert-${type} alert-dismissible fade show`;
    alert.innerHTML = `
        ${message}
        <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
    `;

    alertContainer.appendChild(alert);

    setTimeout(() => {
        alert.remove();
    }, 4000);
}




//CAMBIAR TABS
function showTab(tab){
    document.getElementById("booksTab").style.display = "none";
    document.getElementById("usersTab").style.display = "none";
    document.getElementById("authorsTab").style.display = "none";
    document.getElementById("loansTab").style.display = "none";

    document.getElementById(tab + "Tab").style.display = "block";
}

//LIBROS
async function loadBooks(){

    try {

        const res = await fetch("/Library/AdminBookServlet");

        const data = await res.json();

        console.log(data);

        let html = "";

        data.forEach(b => {

            html += `
            <tr>
                <td>${b.id}</td>
                <td>${b.title}</td>
                <td>${b.author}</td>
                <td>${b.estado || "Disponible"}</td>

                <td>
                    <button class="btn btn-warning"
                        onclick="toggleBook(${b.id})">
                        Cambiar Estado
                    </button>
                </td>
            </tr>
            `;
        });

        document.getElementById("booksTable").innerHTML = html;

    } catch(error){

        console.error("Error cargando libros:", error);

    }
}
async function toggleBook(id){
    await fetch("/Library/AdminBookServlet", {
        method: "POST",
        body: new URLSearchParams({
            id: id,
            action: "toggle"
        })
    });
    loadBooks();
    loadStats();
}

//USERS
async function loadUsers(){
    const res = await fetch("/Library/AdminUserServlet");
    const data = await res.json();

    let html = "";

    data.forEach(u => {
        html += `
        <tr>
            <td>${u.id}</td>
            <td>${u.name}</td>
            <td>${u.email}</td>
            <td>${u.phone}</td>
            <td>${u.estado}</td>
        
            <td>
                <button class="btn btn-warning"
                    onclick="toggleUser(${u.id})">
                    Cambiar Estado
                </button>
            </td>
        </tr>
        `;
    });

    document.getElementById("usersTable").innerHTML = html;
}

async function toggleUser(id){
    await fetch("/Library/AdminUserServlet", {
        method: "POST",
        body: new URLSearchParams({
            id: id
        })
    });
    loadUsers();
    loadStats();
}

//AUTHORS
async function loadAuthors(){
    const res = await fetch("/Library/AdminAuthorServlet");
    const data = await res.json();

    let html = "";

    data.forEach(a => {
        html += `
        <tr>
            <td>${a.id}</td>
            <td>${a.name} ${a.lastname}</td>
            <td>${a.nationality}</td>
            <td>${a.estado}</td>
            <td>
                <button class="btn btn-warning"
                    onclick="toggleAuthor(${a.id})">
                    Cambiar Estado
                </button>
            </td>
        </tr>
        `;
    });

    document.getElementById("authorsTable").innerHTML = html;
}

async function toggleAuthor(id){
    await fetch("/Library/AdminAuthorServlet", {
        method: "POST",
        body: new URLSearchParams({
            id: id,
            action: "toggle"
        })
    });

    loadAuthors();
    loadStats();
}

// LOANS
async function loadLoans(){
    const res = await fetch("/Library/AdminLoanServlet");
    const data = await res.json();

    let html = "";

    data.forEach(l => {
        html += `
        <tr>
            <td>${l.id}</td>
            <td>${l.book}</td>
            <td>${l.user}</td>
            <td>${l.estado}</td>
            <td>
                ${
                    l.estado === "prestado"
                    ? `<button class="btn btn-success" onclick="returnLoan(${l.id})">Devolver</button>`
                    : `<span class="text-muted">✔ Devuelto</span>`
                }
            </td>
        </tr>
        `;
    });

    document.getElementById("loansTable").innerHTML = html;
}

async function returnLoan(id){
    await fetch("/Library/AdminLoanServlet", {
        method: "POST",
        body: new URLSearchParams({ id })
    });

    loadLoans();
    loadStats();
}


async function addAuthor(){

    const name = document.getElementById("authorName").value.trim();
    const lastname = document.getElementById("authorLastname").value.trim();
    const nationality = document.getElementById("authorNationality").value.trim();

    //VALIDACIÓN
    if(!name || !lastname || !nationality){
        showAlert("Todos los campos son obligatorios", "danger");
        return;
    }

    const params = new URLSearchParams();
    params.append("action", "add");
    params.append("name", name);
    params.append("lastname", lastname);
    params.append("nationality", nationality);

    const res = await fetch("/Library/AdminAuthorServlet", {
        method: "POST",
        body: params
    });

    const text = await res.text();

    if(res.ok && text === "OK"){
        showAlert("Autor agregado correctamente", "success");

        // LIMPIAR CAMPOS
        document.getElementById("authorName").value = "";
        document.getElementById("authorLastname").value = "";
        document.getElementById("authorNationality").value = "";

        loadAuthors();
        loadStats();
    } else {
        showAlert(text, "danger");
    }
}

async function addBook(){

    const title = document.getElementById("bookTitle").value.trim();
    const isbn = document.getElementById("bookIsbn").value.trim();
    const year = document.getElementById("bookYear").value.trim();
    const authorId = document.getElementById("bookAuthorId").value.trim();
    const fileInput = document.getElementById("bookImage");
    if(!title || !isbn || !year || !authorId || fileInput.files.length === 0){
        showAlert("Todos los campos son obligatorios", "danger");
        return;
    }
    
    const formData = new FormData();

    formData.append("action", "add");
    formData.append("title", document.getElementById("bookTitle").value);
    formData.append("isbn", document.getElementById("bookIsbn").value);
    formData.append("year", document.getElementById("bookYear").value);
    formData.append("authorId", document.getElementById("bookAuthorId").value);    
    formData.append("image", fileInput.files[0]); 

    
    
    const res = await fetch("/Library/AdminBookServlet", {
        method: "POST",
        body: formData
    });

    const text = await res.text();

    if(text === "OK"){
        showAlert("Libro agregado correctamente", "success");

        // limpiar
        document.getElementById("bookTitle").value = "";
        document.getElementById("bookIsbn").value = "";
        document.getElementById("bookYear").value = "";
        document.getElementById("bookAuthorId").value = "";
        fileInput.value = "";
        document.getElementById("previewImage").style.display = "none";
        document.getElementById("previewImage").src = "";

        loadBooks();
        loadStats();
    } else {
        showAlert(text, "danger");
    }
}

async function loadStats(){

    try{

        const res = await fetch("/Library/AdminStatsServlet");

        const data = await res.json();

        console.log("Stats:", data);

        document.getElementById("totalBooks").innerText = data.totalBooks;
        document.getElementById("borrowedBooks").innerText = data.borrowedBooks;
        document.getElementById("returnedBooks").innerText = data.returnedBooks;

        document.getElementById("totalUsers").innerText = data.totalUsers;
        document.getElementById("usersWithLoans").innerText = data.usersWithLoans;

        document.getElementById("totalAuthors").innerText = data.totalAuthors;

    }catch(error){

        console.error("Error cargando estadísticas:", error);

    }
}

function setupDragAndDrop(){

    const dropZone = document.getElementById("dropZone");
    const fileInput = document.getElementById("bookImage");
    const preview = document.getElementById("previewImage");

    // 🔥 Click abre selector
    dropZone.addEventListener("click", () => {
        fileInput.click();
    });

    // 🔥 Drag visual
    dropZone.addEventListener("dragover", (e) => {
        e.preventDefault();
        dropZone.classList.add("border-primary");
    });

    dropZone.addEventListener("dragleave", () => {
        dropZone.classList.remove("border-primary");
    });

    // 🔥 Soltar imagen
    dropZone.addEventListener("drop", (e) => {

        e.preventDefault();

        dropZone.classList.remove("border-primary");

        const files = e.dataTransfer.files;

        if(files.length > 0){

            fileInput.files = files;

            showPreview(files[0]);
        }
    });

    // 🔥 Preview normal
    fileInput.addEventListener("change", () => {

        if(fileInput.files.length > 0){
            showPreview(fileInput.files[0]);
        }
    });

    function showPreview(file){

        const reader = new FileReader();

        reader.onload = function(e){

            preview.src = e.target.result;
            preview.style.display = "block";
        };

        reader.readAsDataURL(file);
    }
}


window.onload = () => {

    setupDragAndDrop();

    loadStats();

    loadBooks();
    loadUsers();
    loadAuthors();
    loadLoans();
};