package com.jcm.automacao.services;

import org.sikuli.script.FindFailed;
import org.sikuli.script.ImagePath;
import org.sikuli.script.Key;
import org.sikuli.script.Match;
import org.sikuli.script.Pattern;
import org.sikuli.script.Screen;

public class OpenOffice {

	public void abrirOpenOffice() {
		ImagePath.add("images");
		Screen tela = new Screen();

		try {
			System.out.println("⏳ Aguardando 5 segundos... Minimize a IDE!");
			Thread.sleep(5000);

			System.out.println("Iniciando busca visual...");

			Pattern imagem = new Pattern("openOffice.jpg").similar(0.6f);

			// Busca usando o padrão customizado
			Match alvo = tela.wait(imagem, 5.0);
			System.out.println("icone localizado: " + alvo.getScore());

			// Executa o clique na coordenada exata encontrada
			tela.doubleClick(alvo);
			System.out.println("Sucesso! abriu.");

		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		} catch (FindFailed e) {
			System.err.println("Erro de busca visual: " + e.getMessage());
		}
	}
	
	public void abrirTexto() {
		ImagePath.add("images");
		Screen tela = new Screen();

		try {
			System.out.println("Iniciando busca visual...");
			Thread.sleep(1000);

			Pattern imagem = new Pattern("abrirTexto.jpg").similar(0.6f);

			// Busca usando o padrão customizado
			Match alvo = tela.wait(imagem, 5.0);
			System.out.println("icone localizado: " + alvo.getScore());

			// Executa o clique na coordenada exata encontrada
			tela.doubleClick(alvo);
			System.out.println("Sucesso! abriu texto.");

		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		} catch (FindFailed e) {
			System.err.println("Erro de busca visual: " + e.getMessage());
		}
	}
	
	public void alterarTamanhoFonte() {
		ImagePath.add("images");
		Screen tela = new Screen();

		try {
			System.out.println("Iniciando busca visual...");
			Thread.sleep(1000);

			Pattern imagem = new Pattern("tamanhoTexto.jpg").similar(0.90f);

			// Busca usando o padrão customizado
			Match alvo = tela.wait(imagem, 5.0);
			System.out.println("icone localizado: " + alvo.getScore());

			// Executa o clique na coordenada exata encontrada
			alvo.click(alvo.getTarget().offset(-30, 0));
			
            // 4. Garantia absoluta: Envia um CTRL + A para selecionar todo o texto caso o duplo clique não tenha pego tudo
            tela.type("a", Key.CTRL);
            Thread.sleep(100);
            
            // Apaga o número antigo
            tela.type(Key.BACKSPACE);
            Thread.sleep(100);
            
            // 5. Digita o novo número desejado e pressiona ENTER para aplicar a alteração
            tela.type("45");
            tela.type(Key.ENTER);
            
            System.out.println("Alterado o tamanho com sucesso!");

		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		} catch (FindFailed e) {
			System.err.println("Erro de busca visual: " + e.getMessage());
		}
	}
	
	public void digitar() {
		 Screen tela = new Screen();
		try {
            System.out.println("Inserindo o texto no documento...");

            // 1. Cria o padrão visual do topo/canto da página com 80% de precisão
            Pattern paginaBranca = new Pattern("digitar.jpg").similar(0.80f);
            
            // 2. Aguarda a folha estar visível e salva a localização
            Match alvoPagina = tela.wait(paginaBranca, 5.0);
            
            // 3. Clica na folha. Como pegamos o canto da página no print, mandamos o robô 
            // clicar um pouco mais para baixo e para a direita (offset) para cair bem no meio do papel
            alvoPagina.click(alvoPagina.getTarget().offset(50, 50));
            Thread.sleep(300); // Aguarda o cursor do Windows começar a piscar na folha

            // 4. Digita o texto completo enviado por parâmetro
            tela.type("Mudaram as estações, mas nada mudou....");
            
            System.out.println("Texto inserido com sucesso!");

        } catch (FindFailed e) {
            System.err.println("Erro: Não consegui localizar a área da página para digitar. -> " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
	
}
