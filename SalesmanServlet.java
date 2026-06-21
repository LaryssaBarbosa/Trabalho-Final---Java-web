package br.com.faculdade.servlet;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import br.com.faculdade.dao.SalesmanDAO;
import br.com.faculdade.model.Salesman;

@WebServlet("/SalesmanServlet")
public class SalesmanServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private SalesmanDAO dao = new SalesmanDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String acao = request.getParameter("acao");
        
        try {
            if (acao != null && acao.equals("excluir")) {
                int id = Integer.parseInt(request.getParameter("id"));
                
                try {
                    dao.excluir(id);
                    response.sendRedirect("SalesmanServlet?acao=listar");
                } catch (Exception e) {
                    // Verifica se a causa do erro foi restrição de Chave Estrangeira (vinculo no banco)
                    if (e.getMessage().contains("foreign key constraint fails") || e instanceof SQLIntegrityConstraintViolationException) {
                        response.setContentType("text/html;charset=UTF-8");
                        java.io.PrintWriter out = response.getWriter();
                        out.println("<script type='text/javascript'>");
                        out.println("alert('Erro: Não é possível excluir este vendedor porque existem clientes ou ordens associados a ele no sistema!');");
                        out.println("window.location.href='SalesmanServlet?acao=listar';");
                        out.println("</script>");
                    } else {
                        // Se for outro tipo de erro de SQL, repassa
                        throw new SQLException(e);
                    }
                }
                
            } else {
                List<Salesman> lista = dao.listarTodos();
                request.setAttribute("listaVendedores", lista);
                request.getRequestDispatcher("lista_vendedores.jsp").forward(request, response);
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
        String city = request.getParameter("txtCidade");
        String comissaoStr = request.getParameter("txtComissao");
        
        Salesman vendedor = new Salesman();
        vendedor.setName(nome);
        vendedor.setCity(city);
        
        try {
            vendedor.setCommission(new BigDecimal(comissaoStr));
        } catch (Exception e) {
            vendedor.setCommission(BigDecimal.ZERO);
        }
        
        try {
            if (idStr != null && !idStr.trim().isEmpty()) {
                vendedor.setSalesmanId(Integer.parseInt(idStr.trim()));
                dao.atualizar(vendedor);
            } else {
                dao.salvar(vendedor);
            }
            
            response.sendRedirect("SalesmanServlet?acao=listar");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}