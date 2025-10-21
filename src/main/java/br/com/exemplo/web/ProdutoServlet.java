package br.com.exemplo.web;

import br.com.exemplo.dto.ProdutoDTO;
import br.com.exemplo.service.ProdutoService;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "ProdutoServlet", urlPatterns = {"/produtos"})
public class ProdutoServlet extends HttpServlet {

    private ProdutoService service;

    @Override
    public void init() throws ServletException {
        super.init();
        service = new ProdutoService();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<ProdutoDTO> lista = service.listarProdutosParaVitrine();
        req.setAttribute("produtos", lista);
        RequestDispatcher rd = req.getRequestDispatcher("/WEB-INF/views/produtos.jsp");
        rd.forward(req, resp);
    }
}
