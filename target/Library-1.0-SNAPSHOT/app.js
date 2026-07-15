let selectedBookId = null;
let selectedBook = null;

//  CARGAR LIBROS
async function loadBooks() {
    try {
        const res = await fetch("/Library/BookServlet");
        const books = await res.json();

        console.log("📚 Libros:", books);

        const container = document.getElementById("booksContainer");
        container.innerHTML = "";

        books.forEach(book => {
            container.innerHTML += `
            <div class="col-md-4 mb-4">
                <div class="card shadow h-100">
                    <img src="${(book.imagen && book.imagen !== "null") 
                        ? '/Library/image?name=' + book.imagen 
                        : 'imagenes/default.jpg'}"
                        class="card-img-top">

                    <div class="card-body">
                        <h5 class="card-title">${book.title}</h5>
                        <p class="card-text text-muted">${book.author}</p>

                        <button class="btn btn-primary w-100"
                            onclick='openModal(${book.id}, "${book.title}", "${book.author}")'>
                            Pedir prestado
                        </button>
                    </div>
                </div>
            </div>
            `;
        });

    } catch (error) {
        console.error("Error cargando libros:", error);
    }
}

//ABRIR MODAL
function openModal(id, title, author) {
    selectedBookId = id;
    selectedBook = { title, author };
    clearForm(); 

    document.getElementById("bookTitle").innerText = title;

    let modal = new bootstrap.Modal(document.getElementById("loanModal"));
    modal.show();
}

// VALIDAR EMAIL
function validateEmail(email) {
    return email.endsWith("@pca.edu.co");
}

function showAlert(message, type = "success") {

    const alertContainer = document.getElementById("alertContainer");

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

async function crearPrestamo() {

    const params = new URLSearchParams();
    

    const res = await fetch("/Library/LoanServlet", {
        method: "POST",
        body: params
    });

    const text = await res.text();

    if (!res.ok) {
        //ERROR (correo duplicado)
        showAlert(text, "danger");
        return;
    }

    // TODO BIEN
    showAlert("Préstamo creado correctamente", "success");
    
    clearForm();
}

function clearForm() {
    document.getElementById("name").value = "";
    document.getElementById("lastname").value = "";
    document.getElementById("email").value = "";
    document.getElementById("phone").value = "";
    document.getElementById("loanDate").value = "";
    document.getElementById("returnDate").value = "";
}


// INICIO
window.onload = () => {

    loadBooks();

    // FECHA +30 DÍAS
    document.getElementById("loanDate").addEventListener("change", function () {
        let date = new Date(this.value);
        date.setDate(date.getDate() + 30);

        document.getElementById("returnDate").value =
            date.toISOString().split("T")[0];
    });

    // FORMULARIO PRÉSTAMO
    document.getElementById("loanForm").addEventListener("submit", async function (e) {
        e.preventDefault();

        let email = document.getElementById("email").value;

        if (!validateEmail(email)) {
            alert("Solo correos @pca.edu.co");
            return;
        }

        const params = new URLSearchParams();
        params.append("name", document.getElementById("name").value);
        params.append("lastname", document.getElementById("lastname").value);
        params.append("email", email);
        params.append("phone", document.getElementById("phone").value);
        params.append("loanDate", document.getElementById("loanDate").value);
        params.append("returnDate", document.getElementById("returnDate").value);
        params.append("idBook", selectedBookId);

        try {
            const res = await fetch("/Library/LoanServlet", {
                method: "POST",
                body: params
            });

            const text = await res.text();

            if (text === "OK") {

                // CERRAR MODAL ANTERIOR
                let loanModal = bootstrap.Modal.getInstance(document.getElementById("loanModal"));
                loanModal.hide();

                // LLENAR RESUMEN
                document.getElementById("sBook").innerText = selectedBook.title;
                document.getElementById("sAuthor").innerText = selectedBook.author;
                document.getElementById("sUser").innerText =
                    document.getElementById("name").value + " " +
                    document.getElementById("lastname").value;

                document.getElementById("sLoan").innerText =
                    document.getElementById("loanDate").value;

                document.getElementById("sReturn").innerText =
                    document.getElementById("returnDate").value;
            
                clearForm(); 

                //  ABRIR MODAL RESUMEN
                let summaryModal = new bootstrap.Modal(document.getElementById("summaryModal"));
                summaryModal.show();

                loadBooks();

            } else {
                alert("❌ Error: " + text);
            }

        } catch (error) {
            console.error(error);
            alert("Error de conexión");
        }
    });

    // ? BUSCADOR
    document.getElementById("search").addEventListener("input", function () {

        let text = this.value.toLowerCase();
        const cards = document.querySelectorAll(".card");

        cards.forEach(card => {
            let title = card.querySelector(".card-title").innerText.toLowerCase();
            let author = card.querySelector(".card-text").innerText.toLowerCase();

            if (title.includes(text) || author.includes(text)) {
                card.parentElement.style.display = "block";
            } else {
                card.parentElement.style.display = "none";
            }
        });
    });
};