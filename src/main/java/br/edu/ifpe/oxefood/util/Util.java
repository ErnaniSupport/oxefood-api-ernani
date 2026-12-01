
package br.edu.ifpe.oxefood.util;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.time.LocalDateTime;

import org.springframework.web.multipart.MultipartFile;

public class Util {

    public static final String LOCAL_ARMAZENAMENTO_IMAGENS =
        "D:/IFPE JABOATÃO 2020.2/4º PERIODO/WEB4/ProjetoSala/oxefood-web-ernani/public/imagens_cadastradas";

    public static String fazerUploadImagem(MultipartFile imagem) {

        boolean sucessoUpload = false;
        String nomeArquivoComDataHora = null;

        if (imagem != null && !imagem.isEmpty()) {

            String dataHora = LocalDateTime.now().getYear() + "-"
                    + LocalDateTime.now().getMonthValue() + "-"
                    + LocalDateTime.now().getDayOfMonth() + "-"
                    + LocalDateTime.now().getHour() + "-"
                    + LocalDateTime.now().getMinute() + "-"
                    + LocalDateTime.now().getSecond() + " - ";

            String nomeOriginalArquivo = imagem.getOriginalFilename();
            nomeArquivoComDataHora = dataHora + nomeOriginalArquivo;

            try {

                // Criando o diretório para armazenar o arquivo
                File dir = new File(LOCAL_ARMAZENAMENTO_IMAGENS);

                if (!dir.exists()) {
                    dir.mkdirs();
                }

                // Criando o arquivo no diretório
                File serverFile = new File(dir, nomeArquivoComDataHora);

                BufferedOutputStream stream =
                    new BufferedOutputStream(new FileOutputStream(serverFile));

                stream.write(imagem.getBytes());
                stream.close();

                System.out.println("Arquivo armazenado em: "
                    + serverFile.getAbsolutePath());

                System.out.println("Você fez o upload do arquivo "
                    + nomeOriginalArquivo + " com sucesso");

                sucessoUpload = true;

            } catch (Exception e) {
                System.out.println("Falha ao carregar o arquivo "
                    + nomeOriginalArquivo + " => " + e.getMessage());
            }

        } else {
            System.out.println("Você falhou em carregar o arquivo porque ele está vazio");
        }

        if (sucessoUpload) {
            return nomeArquivoComDataHora;
        } else {
            return null;
        }
    }
}
