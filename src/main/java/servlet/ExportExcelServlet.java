/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servlet;

import dao.AuthorDAO;
import dao.BookDAO;
import dao.LoanDAO;
import dao.UserDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import model.Author;
import model.Book;
import model.Loan;
import model.User;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.IOException;
import java.util.List;

import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xddf.usermodel.chart.*;
import org.apache.poi.xssf.usermodel.XSSFDrawing;
import org.apache.poi.xssf.usermodel.XSSFChart;

/**
 *
 * @author Jainer Acosta
 */
@WebServlet("/ExportExcelServlet")
public class ExportExcelServlet extends HttpServlet {

    private BookDAO bookDAO = new BookDAO();
    private UserDAO userDAO = new UserDAO();
    private AuthorDAO authorDAO = new AuthorDAO();
    private LoanDAO loanDAO = new LoanDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        Workbook workbook = new XSSFWorkbook();

        // 🔥 HOJAS
        Sheet booksSheet = workbook.createSheet("Libros");
        Sheet usersSheet = workbook.createSheet("Usuarios");
        Sheet authorsSheet = workbook.createSheet("Autores");
        Sheet loansSheet = workbook.createSheet("Prestamos");
        Sheet statsSheet = workbook.createSheet("Estadisticas");
        Sheet topBooksSheet = workbook.createSheet("Top Libros");
        Sheet topUsersSheet = workbook.createSheet("Top Usuarios");

        // 🔥 LLENAR DATOS
        loadBooks(booksSheet);
        loadUsers(usersSheet);
        loadAuthors(authorsSheet);
        loadLoans(loansSheet);
        loadStats(statsSheet);
        loadTopBooks(topBooksSheet);
        loadTopUsers(topUsersSheet);

        // 🔥 RESPUESTA
        res.setContentType(
            "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
        );

        res.setHeader(
            "Content-Disposition",
            "attachment; filename=reporte_biblioteca.xlsx"
        );

        workbook.write(res.getOutputStream());
        workbook.close();
    }

    // ==========================
    // 📚 LIBROS
    // ==========================
    private void loadBooks(Sheet sheet){

        List<Book> books = bookDAO.getAllBooks();

        int rowNum = 0;

        Row header = sheet.createRow(rowNum++);

        header.createCell(0).setCellValue("ID");
        header.createCell(1).setCellValue("Título");
        header.createCell(2).setCellValue("ISBN");
        header.createCell(3).setCellValue("Año");
        header.createCell(4).setCellValue("Estado");

        for(Book b : books){

            Row row = sheet.createRow(rowNum++);

            row.createCell(0).setCellValue(b.getIdBook());
            row.createCell(1).setCellValue(b.getTitle());
            row.createCell(2).setCellValue(b.getIsbn());
            row.createCell(3).setCellValue(b.getYear());
            row.createCell(4).setCellValue(b.getEstado());
        }
    }

    // ==========================
    // 👤 USERS
    // ==========================
    private void loadUsers(Sheet sheet){

        List<User> users = userDAO.getAllUsers();

        int rowNum = 0;

        Row header = sheet.createRow(rowNum++);

        header.createCell(0).setCellValue("ID");
        header.createCell(1).setCellValue("Nombre");
        header.createCell(2).setCellValue("Correo");
        header.createCell(3).setCellValue("Telefono");
        header.createCell(4).setCellValue("Estado");

        for(User u : users){

            Row row = sheet.createRow(rowNum++);

            row.createCell(0).setCellValue(u.getIdUser());
            row.createCell(1).setCellValue(
                u.getName() + " " + u.getLastname()
            );
            row.createCell(2).setCellValue(u.getEmail());
            row.createCell(3).setCellValue(u.getPhone());
            row.createCell(4).setCellValue(u.getEstado());
        }
    }

    // ==========================
    // ✍️ AUTHORS
    // ==========================
    private void loadAuthors(Sheet sheet){

        List<Author> authors = authorDAO.getAllAuthor();

        int rowNum = 0;

        Row header = sheet.createRow(rowNum++);

        header.createCell(0).setCellValue("ID");
        header.createCell(1).setCellValue("Nombre");
        header.createCell(2).setCellValue("Nacionalidad");
        header.createCell(3).setCellValue("Estado");

        for(Author a : authors){

            Row row = sheet.createRow(rowNum++);

            row.createCell(0).setCellValue(a.getIdAuthor());

            row.createCell(1).setCellValue(
                a.getName() + " " + a.getLastname()
            );

            row.createCell(2).setCellValue(a.getNationality());
            row.createCell(3).setCellValue(a.getEstado());
        }
    }

    // ==========================
    // 🔄 LOANS
    // ==========================
    private void loadLoans(Sheet sheet){

        List<Loan> loans = loanDAO.getAllLoans();

        int rowNum = 0;

        Row header = sheet.createRow(rowNum++);

        header.createCell(0).setCellValue("ID");
        header.createCell(1).setCellValue("Libro");
        header.createCell(2).setCellValue("Usuario");
        header.createCell(3).setCellValue("Fecha Prestamo");
        header.createCell(4).setCellValue("Fecha Devolucion");
        header.createCell(5).setCellValue("Estado");

        for(Loan l : loans){

            Row row = sheet.createRow(rowNum++);

            row.createCell(0).setCellValue(l.getIdLoan());

            row.createCell(1).setCellValue(
                l.getBook().getTitle()
            );

            row.createCell(2).setCellValue(
                l.getUser().getName()
            );

            row.createCell(3).setCellValue(
                l.getLoanDate().toString()
            );

            row.createCell(4).setCellValue(
                l.getReturnDate().toString()
            );

            row.createCell(5).setCellValue(
                l.getEstado()
            );
        }
    }
    
    private void loadStats(Sheet sheet){

        int rowNum = 0;

        Row header = sheet.createRow(rowNum++);

        header.createCell(0).setCellValue("Metrica");
        header.createCell(1).setCellValue("Valor");

        Row r1 = sheet.createRow(rowNum++);
        r1.createCell(0).setCellValue("Total Libros");
        r1.createCell(1).setCellValue(bookDAO.countBooks());

        Row r2 = sheet.createRow(rowNum++);
        r2.createCell(0).setCellValue("Libros Disponibles");
        r2.createCell(1).setCellValue(bookDAO.countAvailableBooks());

        Row r3 = sheet.createRow(rowNum++);
        r3.createCell(0).setCellValue("Libros Prestados");
        r3.createCell(1).setCellValue(bookDAO.countBorrowedBooks());

        Row r4 = sheet.createRow(rowNum++);
        r4.createCell(0).setCellValue("Usuarios Registrados");
        r4.createCell(1).setCellValue(userDAO.countUsers());

        Row r5 = sheet.createRow(rowNum++);
        r5.createCell(0).setCellValue("Autores Registrados");
        r5.createCell(1).setCellValue(authorDAO.countAuthors());

        Row r6 = sheet.createRow(rowNum++);
        r6.createCell(0).setCellValue("Prestamos Totales");
        r6.createCell(1).setCellValue(loanDAO.countLoans());

        Row r7 = sheet.createRow(rowNum++);
        r7.createCell(0).setCellValue("Prestamos Activos");
        r7.createCell(1).setCellValue(loanDAO.countActiveLoans());

        Row r8 = sheet.createRow(rowNum++);
        r8.createCell(0).setCellValue("Prestamos Devueltos");
        r8.createCell(1).setCellValue(loanDAO.countReturnedLoans());
    }
    private void loadTopBooks(Sheet sheet){

    List<String[]> books = bookDAO.getTopBooks();

    int rowNum = 0;

    // 🔥 HEADER
    Row header = sheet.createRow(rowNum++);

    header.createCell(0).setCellValue("Libro");
    header.createCell(1).setCellValue("Cantidad Prestamos");

    // 🔥 DATOS
    for(String[] b : books){

        Row row = sheet.createRow(rowNum++);

        row.createCell(0).setCellValue(b[0]);
        row.createCell(1).setCellValue(Integer.parseInt(b[1]));
    }

    // 🔥 AUTO SIZE
    sheet.autoSizeColumn(0);
    sheet.autoSizeColumn(1);

    // =========================================
    // 📊 CREAR GRÁFICA
    // =========================================

    XSSFDrawing drawing =
        (XSSFDrawing) sheet.createDrawingPatriarch();

    ClientAnchor anchor =
        drawing.createAnchor(0,0,0,0,3,1,10,20);

    XSSFChart chart = drawing.createChart(anchor);

    chart.setTitleText("Top Libros Más Prestados");
    chart.setTitleOverlay(false);

    XDDFChartLegend legend = chart.getOrAddLegend();
    legend.setPosition(LegendPosition.TOP_RIGHT);

    // 🔥 EJE X
    XDDFCategoryAxis bottomAxis =
        chart.createCategoryAxis(AxisPosition.BOTTOM);

    bottomAxis.setTitle("Libros");

    // 🔥 EJE Y
    XDDFValueAxis leftAxis =
        chart.createValueAxis(AxisPosition.LEFT);

    leftAxis.setTitle("Cantidad");

    // 🔥 DATOS EXCEL
    XDDFDataSource<String> titles =
        XDDFDataSourcesFactory.fromStringCellRange(
            (org.apache.poi.xssf.usermodel.XSSFSheet) sheet,
            new CellRangeAddress(1, books.size(), 0, 0)
        );

    XDDFNumericalDataSource<Double> values =
        XDDFDataSourcesFactory.fromNumericCellRange(
            (org.apache.poi.xssf.usermodel.XSSFSheet) sheet,
            new CellRangeAddress(1, books.size(), 1, 1)
        );

    // 🔥 TIPO GRÁFICA
    XDDFChartData data =
        chart.createData(ChartTypes.BAR, bottomAxis, leftAxis);

    XDDFChartData.Series series =
        data.addSeries(titles, values);

    series.setTitle("Préstamos", null);

    chart.plot(data);
}
    private void loadTopUsers(Sheet sheet){

    List<String[]> users = userDAO.getTopUsers();

    int rowNum = 0;

    // 🔥 HEADER
    Row header = sheet.createRow(rowNum++);

    header.createCell(0).setCellValue("Usuario");
    header.createCell(1).setCellValue("Cantidad Prestamos");

    // 🔥 DATOS
    for(String[] u : users){

        Row row = sheet.createRow(rowNum++);

        row.createCell(0).setCellValue(u[0]);
        row.createCell(1).setCellValue(Integer.parseInt(u[1]));
    }

    // 🔥 AUTO SIZE
    sheet.autoSizeColumn(0);
    sheet.autoSizeColumn(1);

    // ======================================
    // 📊 GRÁFICA
    // ======================================

    XSSFDrawing drawing =
        (XSSFDrawing) sheet.createDrawingPatriarch();

    ClientAnchor anchor =
        drawing.createAnchor(0,0,0,0,3,1,10,20);

    XSSFChart chart = drawing.createChart(anchor);

    chart.setTitleText("Usuarios con Más Préstamos");
    chart.setTitleOverlay(false);

    XDDFChartLegend legend = chart.getOrAddLegend();
    legend.setPosition(LegendPosition.TOP_RIGHT);

    // 🔥 EJE X
    XDDFCategoryAxis bottomAxis =
        chart.createCategoryAxis(AxisPosition.BOTTOM);

    bottomAxis.setTitle("Usuarios");

    // 🔥 EJE Y
    XDDFValueAxis leftAxis =
        chart.createValueAxis(AxisPosition.LEFT);

    leftAxis.setTitle("Cantidad");

    // 🔥 DATOS
    XDDFDataSource<String> names =
        XDDFDataSourcesFactory.fromStringCellRange(
            (org.apache.poi.xssf.usermodel.XSSFSheet) sheet,
            new CellRangeAddress(1, users.size(), 0, 0)
        );

    XDDFNumericalDataSource<Double> values =
        XDDFDataSourcesFactory.fromNumericCellRange(
            (org.apache.poi.xssf.usermodel.XSSFSheet) sheet,
            new CellRangeAddress(1, users.size(), 1, 1)
        );

    XDDFChartData data =
        chart.createData(ChartTypes.BAR, bottomAxis, leftAxis);

    XDDFChartData.Series series =
        data.addSeries(names, values);

    series.setTitle("Préstamos", null);

    chart.plot(data);
}
}