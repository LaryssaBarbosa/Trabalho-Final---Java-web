package br.com.faculdade.servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import br.com.faculdade.dao.CustomerDAO;
import br.com.faculdade.dao.OrdersDAO;
import br.com.faculdade.dao.SalesmanDAO;
import br.com.faculdade.model.Customer;
import br.com.faculdade.model.Orders;
import br.com.faculdade.model.Salesman;

@WebServlet("/OrdersServlet")
public class OrdersServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private OrdersDAO ordersDao = new OrdersDAO();
    private CustomerDAO customerDao = new CustomerDAO();
    private SalesmanDAO salesmanDao = new SalesmanDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String acao = request.getParameter("acao");
        
        try {
            if (acao != null && acao.equals("excluir")) {
                int id = Integer.parseInt(request.getParameter("id"));
                ordersDao.excluir(id);
                response.sendRedirect("OrdersServlet?acao=listar");
                
            } else if (acao != null && acao.equals("novo")) {
                List<Customer> clientes = customerDao.listarTodos();
                List<Salesman> vendedores = salesmanDao.listarTodos();
                
                request.setAttribute("listaClientes", clientes);
                request.setAttribute("listaVendedores", vendedores);
                request.getRequestDispatcher("cadastro_ordem.jsp").forward(request, response);
                
            } else if (acao != null && acao.equals("editar")) {
                List<Customer> clientes = customerDao.listarTodos();
                List<Salesman> vendedores = salesmanDao.listarTodos();
                
                request.setAttribute("listaClientes", clientes);
                request.setAttribute("listaVendedores", vendedores);
                request.getRequestDispatcher("atualizar_ordem.jsp").forward(request, response);
                
            } else {
                List<Orders> lista = ordersDao.listarTodos();
                request.setAttribute("listaOrdens", lista);
                request.getRequestDispatcher("lista_ordens.jsp").forward(request, response);
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");
        
        String ordNoStr = request.getParameter("txtOrdNo");
        String purchAmtStr = request.getParameter("txtPurchAmt");
        String ordDateStr = request.getParameter("txtOrdDate");
        String customerIdStr = request.getParameter("selCliente");
        String salesmanIdStr = request.getParameter("selVendedor");
        
        String ehEdicao = request.getParameter("txtIsEdit");
        
        Orders ordem = new Orders();
        
        try {
            ordem.setOrdNo(Integer.parseInt(ordNoStr));
            ordem.setPurchAmt(Double.parseDouble(purchAmtStr));
            
            Date dataFinal = null;
            
            // Verifica se a data veio digitada no padrão brasileiro (com barras)
            if (ordDateStr != null && ordDateStr.contains("/")) {
                try {
                    dataFinal = new SimpleDateFormat("dd/MM/yyyy").parse(ordDateStr);
                } catch (Exception e) {
                    // Evita quebra caso o formato esteja ligeiramente incorreto
                }
            } 
            // Verifica se veio no padrão do calendário HTML (com traços)
            else if (ordDateStr != null && ordDateStr.contains("-")) {
                try {
                    dataFinal = new SimpleDateFormat("yyyy-MM-dd").parse(ordDateStr);
                } catch (Exception e) {
                    // Evita quebra
                }
            }
            
            // Se o campo veio vazio ou inválido, assume a data de hoje para não quebrar o banco
            if (dataFinal == null) {
                dataFinal = new Date();
            }
            
            ordem.setOrdDate(dataFinal);
            
            ordem.setCustomerId(Integer.parseInt(customerIdStr));
            ordem.setSalesmanId(Integer.parseInt(salesmanIdStr));
            
            if (ehEdicao != null && ehEdicao.equals("true")) {
                ordersDao.atualizar(ordem);
            } else {
                ordersDao.salvar(ordem);
            }
            
            response.sendRedirect("OrdersServlet?acao=listar");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}