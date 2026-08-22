package com.jcm.automacao;

import com.jcm.automacao.services.Lixeira;
import com.jcm.automacao.services.OpenOffice;

public class App {
	
	public static void main(String[] args) {		
		Lixeira lixeira = new Lixeira();
		OpenOffice oppenOffice = new OpenOffice();
		lixeira.abrirFecharLixeira();
		oppenOffice.abrirOpenOffice();
		oppenOffice.abrirTexto();
		oppenOffice.alterarTamanhoFonte();
		oppenOffice.digitar();
		
	}
}