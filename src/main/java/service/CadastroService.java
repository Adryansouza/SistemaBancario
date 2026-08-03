package service;

import model.Cliente;
import model.ContaBancaria;
import model.PessoaFisica;
import model.PessoaJuridica;
import repository.ClienteRepository;
import repository.ContasRepository;

import java.util.Scanner;

public class CadastroService {

    Scanner scanner = new Scanner(System.in);
    private Cliente clienteCadastrado;
    private ClienteRepository clienteRepository = new ClienteRepository();
    private ContasRepository contasRepository = new ContasRepository();

    public Cliente getClienteCadastrado() {
        return clienteCadastrado;
    }

    public void Cadastro() {
        try {
            System.out.println("Cadastro como pf ou pj?");
            String opcaoLogin = scanner.nextLine().toLowerCase();

            switch (opcaoLogin) {

                case "pf":
                    PessoaFisica pf = new PessoaFisica();

                    cadastrarDadosPessoaFisica(pf);
                    validarCpf(pf);
                    validarTelefone(pf);
                    validarSenha(pf);

                    clienteCadastrado = pf;
                    Long clienteIdPf = clienteRepository.adicionarCliente(clienteCadastrado);
                    ContaBancaria contaPf = contasRepository.criarContaPadrao(clienteIdPf, lerUfAgencia());
                    clienteCadastrado.setConta(contaPf);

                    System.out.println("Pessoa fisica cadastrada com sucesso!");
                    System.out.println("Agencia: " + contaPf.getAgencia());
                    System.out.println("Conta: " + contaPf.getNumeroConta());
                    break;

                case "pj":
                    PessoaJuridica pj = new PessoaJuridica();

                    cadastrarDadosPessoaJuridica(pj);
                    validarCnpj(pj);
                    validarTelefone(pj);
                    validarSenha(pj);

                    clienteCadastrado = pj;
                    Long clienteIdPj = clienteRepository.adicionarCliente(clienteCadastrado);
                    ContaBancaria contaPj = contasRepository.criarContaPadrao(clienteIdPj, lerUfAgencia());
                    clienteCadastrado.setConta(contaPj);

                    System.out.println("Pessoa juridica cadastrada com sucesso!");
                    System.out.println("Agencia: " + contaPj.getAgencia());
                    System.out.println("Conta: " + contaPj.getNumeroConta());
                    break;

                default:
                    clienteCadastrado = null;
                    System.out.println("Opcao invalida! Digite apenas 'pf' ou 'pj'.");
                    break;
            }
        } catch (Exception e) {
            System.out.println("Erro ao realizar cadastro: " + e.getMessage());
            e.printStackTrace();
            clienteCadastrado = null;
        }
    }

    public void cadastrarDadosPessoaFisica(PessoaFisica pf) {
        pf.setNome(lerCampoObrigatorio(
                "Digite seu nome completo: ",
                "Erro: O nome nao pode ficar em branco! Tente novamente."));

        pf.setAge(lerCampoObrigatorio(
                "Digite sua data de nascimento (DD/MM/AAAA): ",
                "Erro: A data nao pode ficar em branco!"));

        String endereco = lerCampoObrigatorio(
                "Digite seu endereco: ",
                "Erro: O endereco nao pode ficar em branco!");

        pf.setAddress(endereco);
        pf.setEndereco(endereco);
    }

    public String lerUfAgencia() {
        while (true) {
            System.out.println("Digite o seu Estado (ex: MG, SP, RJ):");
            String uf = scanner.nextLine().trim().replaceAll("[^A-Za-z]", "").toUpperCase();

            if (uf.length() == 2) {
                return uf;
            }

            System.out.println("UF invalida. Digite apenas 2 letras.");
        }
    }

    public void cadastrarDadosPessoaJuridica(PessoaJuridica pj) {
        pj.setNome(lerCampoObrigatorio(
                "Nome: ",
                "Erro: O nome nao pode ficar em branco! Tente novamente."));

        pj.setRazaoSocial(lerCampoObrigatorio(
                "Razao Social: ",
                "Erro: A razao social nao pode ficar em branco! Tente novamente."));

        pj.setEndereco(lerCampoObrigatorio(
                "Digite seu endereco: ",
                "Erro: O endereco nao pode ficar em branco!"));
    }

    public void validarCpf(PessoaFisica pf) {
        boolean cpfValido = false;

        while (!cpfValido) {
            System.out.println("Digite seu CPF (apenas numeros):");
            String cpf = scanner.nextLine();

            cpf = cpf.replaceAll("[^0-9]", "");

            if (cpf.length() != 11) {
                System.out.println("CPF deve ter 11 digitos, tente novamente.");
            } else {
                cpfValido = true;
                pf.setDocumento(cpf);
            }
        }
    }

    public void validarCnpj(PessoaJuridica pj) {
        boolean cnpjValido = false;

        while (!cnpjValido) {
            System.out.println("Digite seu CNPJ (apenas numeros):");
            String cnpj = scanner.nextLine();

            if (!isCnpjValido(cnpj)) {
                System.out.println("CNPJ invalido ou com formato incorreto. Tente novamente.");
            } else {
                cnpjValido = true;
                pj.setDocumento(cnpj.replaceAll("[^0-9]", ""));
                System.out.println("CNPJ validado com sucesso!");
            }
        }
    }

    public void validarTelefone(Cliente cliente) {
        boolean telefoneValido = false;

        while (!telefoneValido) {
            System.out.println("Digite seu telefone:");
            String telefone = scanner.nextLine();

            if (telefone.isBlank()) {
                System.out.println("Erro: O telefone nao pode ficar em branco! Tente novamente.");
            } else {
                cliente.setTelefone(telefone);
                telefoneValido = true;
            }
        }
    }

    public static boolean isCnpjValido(String cnpj) {

        cnpj = cnpj.replaceAll("[^0-9]", "");

        if (cnpj.length() != 14 ||
                cnpj.equals("00000000000000") || cnpj.equals("11111111111111") ||
                cnpj.equals("22222222222222") || cnpj.equals("33333333333333") ||
                cnpj.equals("44444444444444") || cnpj.equals("55555555555555") ||
                cnpj.equals("66666666666666") || cnpj.equals("77777777777777") ||
                cnpj.equals("88888888888888") || cnpj.equals("99999999999999")) {
            return false;
        }

        try {

            int soma = 0;
            int peso = 5;
            for (int i = 0; i < 12; i++) {
                int num = (int) (cnpj.charAt(i) - 48);
                soma += (num * peso);
                peso--;
                if (peso < 2)
                    peso = 9;
            }

            int resto = soma % 11;
            char digito13 = (resto < 2) ? '0' : (char) ((11 - resto) + 48);

            soma = 0;
            peso = 6;
            for (int i = 0; i < 13; i++) {
                int num = (int) (cnpj.charAt(i) - 48);
                soma += (num * peso);
                peso--;
                if (peso < 2)
                    peso = 9;
            }

            resto = soma % 11;
            char digito14 = (resto < 2) ? '0' : (char) ((11 - resto) + 48);

            return (digito13 == cnpj.charAt(12)) && (digito14 == cnpj.charAt(13));

        } catch (Exception e) {
            return false;
        }
    }

    public void validarSenha(Cliente cliente) {

        boolean senhaValida = false;

        while (!senhaValida) {

            System.out.print("Digite uma senha de 8 dígitos (apenas números): ");
            String senhaDigitada = scanner.nextLine().trim();

            if (senhaDigitada.isBlank()) {
                System.out.println("Erro: A senha não pode ficar em branco.\n");
                continue;
            }

            if (!senhaDigitada.matches("\\d+")) {
                System.out.println("Erro: A senha deve conter apenas números.\n");
                continue;
            }

            if (senhaDigitada.length() != 8) {
                System.out.println("Erro: A senha deve possuir exatamente 8 dígitos.\n");
                continue;
            }

            System.out.print("Digite a senha novamente para confirmar: ");
            String confirmacaoSenha = scanner.nextLine().trim();

            if (!senhaDigitada.equals(confirmacaoSenha)) {
                System.out.println("Erro: As senhas nao conferem. Tente novamente.\n");
                continue;
            }

            cliente.setSenha(senhaDigitada);
            senhaValida = true;

            System.out.println("Senha cadastrada com sucesso!");
        }
    }

    public void atualizarCadastro(Cliente cliente) {

        ClienteService clienteService = new ClienteService();

        clienteService.mostrarDadosCliente(cliente);

        System.out.print("""
                O que deseja alterar?
                1 - Nome
                2 - Telefone
                3 - Endereço
                4 - Alterar tudo
                5 - Senha
                6 - Voltar
                Escolha uma opção: """);

        int opcaoEscolhida = scanner.nextInt();
        scanner.nextLine();

        try {

            if (opcaoEscolhida < 1 || opcaoEscolhida > 5) {
                System.out.println("Digite uma opção válida");
            } else {

                switch (opcaoEscolhida) {
                    case 1:
                        boolean nomeValido = false;
                        while (!nomeValido) {
                            System.out.println("Digite seu nome: ");
                            String nomeDigitado = scanner.nextLine();

                            if (nomeDigitado.isBlank()) {
                                System.out.println("Erro: O nome nao pode ficar em branco! Tente novamente.");
                            } else {
                                cliente.setNome(nomeDigitado);
                                clienteRepository.atualizarCliente(cliente);
                                nomeValido = true;
                            }
                        }
                        break;

                    case 2:
                        validarTelefone(cliente);
                        clienteRepository.atualizarCliente(cliente);
                        break;

                    case 3:
                        boolean enderecoValido = false;
                        while (!enderecoValido) {
                            System.out.println("Digite seu endereco: ");
                            String enderecoDigitado = scanner.nextLine();

                            if (enderecoDigitado.isBlank()) {
                                System.out.println("Erro: O endereco nao pode ficar em branco!");
                            } else {
                                cliente.setEndereco(enderecoDigitado);
                                clienteRepository.atualizarCliente(cliente);
                                enderecoValido = true;
                            }
                        }
                        break;

                    case 4:
                        String documentoAtual = cliente.getDocumento();

                        Cliente clienteDoBanco = clienteRepository.buscarCliente(documentoAtual);

                        if (clienteDoBanco == null) {
                            System.out.println("Cliente nao encontrado.");
                            return;
                        }

                        if (clienteDoBanco instanceof PessoaFisica) {
                            PessoaFisica pf = (PessoaFisica) clienteDoBanco;

                            System.out.println("Atualizando cadastro de pessoa fisica.");
                            atualizarDadosComuns(pf);
                            clienteRepository.atualizarCliente(pf);
                            copiarDadosAtualizados(cliente, pf);

                            System.out.println("Cadastro atualizado com sucesso!");

                        } else if (clienteDoBanco instanceof PessoaJuridica) {
                            PessoaJuridica pj = (PessoaJuridica) clienteDoBanco;

                            System.out.println("Atualizando cadastro de pessoa juridica.");
                            atualizarDadosComuns(pj);
                            clienteRepository.atualizarCliente(pj);
                            copiarDadosAtualizados(cliente, pj);

                            System.out.println("Cadastro atualizado com sucesso!");

                        } else {
                            System.out.println("Tipo de cliente invalido.");
                        }
                        break;

                    case 5:
                        String documentoLimpo = cliente.getDocumento();
                        Cliente clienteEncontrado = clienteRepository.buscarCliente(documentoLimpo);

                        System.out.println("Digite sua senha atual: ");
                        String senhaAtual = scanner.next();

                        if (!senhaAtual.equals(clienteEncontrado.getSenha())) {
                            System.out.println("Senha atual incorreta.");
                            break;
                        }
                        System.out.println("Digite a nova senha: ");
                        String novaSenha = scanner.next();

                        System.out.println("Digite a nova senha novamente: ");
                        String confirmarNovaSenha = scanner.next();

                        if (!novaSenha.equals(confirmarNovaSenha)) {
                            System.out.println("As senhas nao sao iguais.");
                            break;
                        }

                        if (!novaSenha.matches("\\d{8}")) {
                            System.out.println("A senha deve conter exatamente 8 numeros.");
                            break;
                        }

                        clienteRepository.atualizarSenha(documentoLimpo, novaSenha);
                        cliente.setSenha(novaSenha);

                        System.out.println("Senha alterada com sucesso!");
                        

                        break;
                    case 6:

                        break;
                }

            }
        } catch (Exception e) {
            System.out.println("Erro ao atualizar cadastro: " + e.getMessage());
        }

    }

    private void atualizarDadosComuns(Cliente cliente) {
        cliente.setNome(
                lerCampoObrigatorio("Digite seu nome: ", "Erro: O nome nao pode ficar em branco! Tente novamente."));
        cliente.setTelefone(lerCampoObrigatorio("Digite seu telefone: ",
                "Erro: O telefone nao pode ficar em branco! Tente novamente."));
        cliente.setEndereco(lerCampoObrigatorio("Digite seu endereco: ", "Erro: O endereco nao pode ficar em branco!"));
    }

    private String lerCampoObrigatorio(String mensagem, String mensagemErro) {
        while (true) {
            System.out.println(mensagem);
            String valorDigitado = scanner.nextLine();

            if (valorDigitado.isBlank()) {
                System.out.println(mensagemErro);
            } else {
                return valorDigitado;
            }
        }
    }

    private void copiarDadosAtualizados(Cliente clienteAtual, Cliente clienteAtualizado) {
        clienteAtual.setNome(clienteAtualizado.getNome());
        clienteAtual.setTelefone(clienteAtualizado.getTelefone());
        clienteAtual.setEndereco(clienteAtualizado.getEndereco());
    }

}
