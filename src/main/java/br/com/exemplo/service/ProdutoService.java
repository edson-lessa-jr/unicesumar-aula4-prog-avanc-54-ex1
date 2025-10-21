package br.com.exemplo.service;

import br.com.exemplo.dao.ProdutoDAO;
import br.com.exemplo.dto.ProdutoDTO;
import br.com.exemplo.model.Produto;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ProdutoService {

    private final ProdutoDAO dao;

    public ProdutoService() {
        this.dao = new ProdutoDAO();
    }

    public List<ProdutoDTO> listarProdutosParaVitrine() {
        List<Produto> entidades = dao.listarTodos();
        List<ProdutoDTO> dtos = new ArrayList<ProdutoDTO>();

        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

        for (int i = 0; i < entidades.size(); i++) {
            Produto p = entidades.get(i);
            String precoFmt = nf.format(p.getPreco());
            ProdutoDTO dto = new ProdutoDTO(p.getId(), p.getNome(), precoFmt, p.isPromocao());
            dtos.add(dto);
        }
        return dtos;
    }
}
