package br.com.rpirez;

import static org.junit.Assert.assertNotNull;

import org.junit.Test;

import br.com.rpirez.dao.AcessorioDAO;
import br.com.rpirez.dao.CarroDAO;
import br.com.rpirez.dao.IAcessorioDAO;
import br.com.rpirez.dao.ICarroDAO;
import br.com.rpirez.dao.IMarcaDAO;
import br.com.rpirez.dao.MarcaDAO;
import br.com.rpirez.domain.Acessorio;
import br.com.rpirez.domain.Carro;
import br.com.rpirez.domain.Marca;


public class CarroTest {

private ICarroDAO carroDao;

private IMarcaDAO marcaDao;

private IAcessorioDAO acessorioDao;
	
	public CarroTest() {
		carroDao = new CarroDAO();
		marcaDao = new MarcaDAO();
		acessorioDao = new AcessorioDAO();
	}

	@Test
	public void cadastrar() {
		Marca marca = criarMarca("M1");
		Acessorio acess = criarAcessorio("B1");
		
		Carro carro = new Carro();
		carro.setCodigo("A1");
		carro.setNome("porshe");
		carro.setCor("Azul");
		carro.setMarca(marca);
		carro.setAcessorio(acess);
		
		carro = carroDao.cadastrar(carro);
		
		assertNotNull(carro);
		assertNotNull(carro.getId());
	}
	
	private Marca criarMarca(String codigo) {
		Marca marca = new Marca();
		marca.setCodigo(codigo);
		marca.setNome("Ferrari");
		return marcaDao.cadastrar(marca);
	}
	
	private Acessorio criarAcessorio(String codigo) {
		Acessorio acess = new Acessorio();
		acess.setCodigo(codigo);
		acess.setNome("Aerofolio");
		return acessorioDao.cadastrar(acess);
	}
}
