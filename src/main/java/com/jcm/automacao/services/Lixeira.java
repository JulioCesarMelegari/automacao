package com.jcm.automacao.services;

import org.sikuli.script.FindFailed;
import org.sikuli.script.ImagePath;
import org.sikuli.script.Match;
import org.sikuli.script.Pattern;
import org.sikuli.script.Screen;

public class Lixeira {

	public void abrirFecharLixeira() {
		ImagePath.add("images");
		Screen tela = new Screen();

		try {
			System.out.println("⏳ Aguardando 5 segundos... Minimize a IDE!");
			Thread.sleep(5000);

			System.out.println("Iniciando busca visual...");

			// 🎯 CORREÇÃO: Cria um padrão visual aceitando 60% de similaridade
			Pattern imagemLixeira = new Pattern("lixeira.jpg").similar(0.6f);
			Pattern imagemLixeiraFechar = new Pattern("fecharLixeira.jpg").similar(0.6f);

			// Busca usando o padrão customizado
			Match alvo = tela.wait(imagemLixeira, 5.0);
			System.out.println("Lixeira localizada! Score de certeza: " + alvo.getScore());

			// Executa o clique na coordenada exata encontrada
			tela.doubleClick(alvo);
			System.out.println("Sucesso! abriu lixeira.");

			System.out.println("⏳ Aguardando para fechar lixeira");
			Thread.sleep(3000);

			Match alvo2 = tela.wait(imagemLixeiraFechar, 5.0);
			System.out.println("botao fechar localizado! Score de certeza: " + alvo2.getScore());
			tela.doubleClick(alvo2);
			System.out.println("Sucesso! fechou lixeira.");

		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		} catch (FindFailed e) {
			System.err.println("Erro de busca visual: " + e.getMessage());
		}
	}

}
