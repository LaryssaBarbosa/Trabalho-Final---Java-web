package br.com.faculdade.servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import br.com.faculdade.dao.CustomerDAO;
import br.com.faculdade.dao.SalesmanDAO;
import br.com.faculdade.model.Customer;
import br.com.faculdade.model.Salesman;

@WebServlet("/CustomerServlet")
public class CustomerServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private CustomerDAO customerDao = new CustomerDAO();
    private SalesmanDAO salesmanDao = new SalesmanDAO(); // Usado para listar os vendedores no formulário

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String acao = request.getParameter("acao");
        
        try {
            if (acao != null && acao.equals("excluir")) {
                int id = Integer.parseInt(request.getParameter("id"));
                customerDao.excluir(id);
                response.sendRedirect("CustomerServlet?acao=listar");
                
            } else if (acao != null && acao.equals("novo")) {
                // Para carregar a tela de cadastro, precisamos mandar a lista de vendedores para o select!
                List<Salesman> vendedores = salesmanDao.listarTodos();
                request.setAttribute("listaVendedores", vendedores);
                request.getRequestDispatcher("cadastro_cliente.jsp").forward(request, response);
                
            } else if (acao != null && acao.equals("editar")) {
                // Para a tela de edição, precisamos da lista de vendedores também
                List<Salesman> vendedores = salesmanDao.listarTodos();
                request.setAttribute("listaVendedores", vendedores);
                request.getRequestDispatcher("atualizar_cliente.jsp").forward(request, response);
                
            } else {
                // Por padrão, lista todos os clientes
                List<Customer> lista = customerDao.listarTodos();
                request.setAttribute("listaClientes", lista);
                request.getRequestDispatcher("lista_clientes.jsp").forward(request, response);
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");
        
        String idStr = request.getParameter("txtId");
        String nome = request.getParameter("txtNome");
        String cidade = request.getParameter("txtCidade");
        String gradeStr = request.getParameter("txtGrade");
        String salesmanIdStr = request.getParameter("selVendedor");
        
        Customer cliente = new Customer();
        cliente.setCustName(nome);
        cliente.setCity(cidade);
        
        try {
            cliente.setGrade(Integer.parseInt(gradeStr));
        } catch (Exception e) {
            cliente.setGrade(0);
        }
        
        try {
            cliente.setSalesmanId(Integer.parseInt(salesmanIdStr));
        } catch (Exception e) {
            cliente.setSalesmanId(0);
        }
        
        try {
            if (idStr != null && !idStr.trim().isEmpty()) {
                cliente.setCustomerId(Integer.parseInt(idStr.trim()));
                customerDao.atualizar(cliente);
            } else {
                customerDao.salvar(cliente);
            }
            response.sendRedirect("CustomerServlet?acao=listar");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}