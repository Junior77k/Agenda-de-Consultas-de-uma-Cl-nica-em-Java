package Clinica;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;
import Clinica.OO.Clinica;
import Clinica.OO.Consulta;
import Clinica.OO.Especialidade;
import Clinica.OO.Medico;
import Clinica.OO.Paciente;
import Clinica.OO.StatusConsulta;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Clinica clinica = new Clinica();


        DateTimeFormatter fmtDia = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter fmtHora = DateTimeFormatter.ofPattern("HH:mm");
        int opcao = 0;

        while (opcao != 8) {
            System.out.println("================");
            System.out.println("1) Cadastrar paciente");
            System.out.println("2) Cadastrar medico");
            System.out.println("3) Agendar consulta");
            System.out.println("4) Listar consultas do dia");
            System.out.println("5) Realizar consulta");
            System.out.println("6) Cancelar consulta");
            System.out.println("7) Faturamento");
            System.out.println("8) Sair");
            System.out.println("================");
            
            try {
                opcao = Integer.parseInt(sc.nextLine());
            }   catch (Exception e) {
                System.out.println("Digite um numero valido");
                opcao = 0;
            }

            if (opcao == 1) {
                System.out.println("Digite o nome: ");
                String nome = sc.nextLine();
                System.out.println("Digite o numero: ");
                String numero = sc.nextLine();
                if (nome.isBlank()) {
                    System.out.println("Nome invalido.");
                } else {
                    clinica.cadastraPaciente(new Paciente(nome, numero));
                    System.out.println("Cadastro feito");
                }
            }

            else if (opcao == 2) {
                System.out.println("Nome: ");
                String nome = sc.nextLine();
                System.out.println("1) CLINICO_GERAL");
                System.out.println("2) PEDIATRA");
                System.out.println("3) CARDIOLOGISTA");
                int opp = 0;
                try {
                    opp = Integer.parseInt(sc.nextLine());
                } catch (Exception e) {
                    System.out.println("Digite um numero valido");
                }
                if (opp >= 1 && opp <= 3) {
                    Especialidade esp = Especialidade.values()[opp - 1];
                    clinica.cadastroMedico(new Medico(nome, esp));
                } else {
                    System.out.println("Cadastro errado");
                }
            }

            else if (opcao == 3) {
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            System.out.println("Nome do paciente: ");
            Paciente paciente = clinica.buscarPaciente(sc.nextLine());
            if (paciente == null) {
                System.out.println("Paciente nao encontrado");
            } else {
                System.out.println("Nome do medico: ");
                Medico medico = clinica.buscarMedico(sc.nextLine());
                if (medico == null) {
                    System.out.println("Medico nao encontrado");
                } else {
                    System.out.println("Data e hora (dd/MM/yyyy HH:mm): ");
                    try {
                LocalDateTime dataHora = LocalDateTime.parse(sc.nextLine(), fmt);
                Consulta c = new Consulta(paciente, medico, dataHora);
                if (clinica.agendar(c, LocalDateTime.now())) {
                    System.out.println("Consulta agendada");
                } else {
                    System.out.println("Nao foi possivel agendar (data passada, fora do horario ou medico ocupado)");
                }
            } catch (Exception e) {
                System.out.println("Data invalida");
            }
                }
            }
            }

            else if (opcao == 4) {

                try {
                    LocalDate dia = LocalDate.parse(sc.nextLine(), fmtDia);
                    ArrayList<Consulta> lista = clinica.consultaDias(dia);

                    if (lista.isEmpty()) {
                        System.out.println("Nenhuma consulta nesse dia");
                    } else {
                        for (int i = 0; i < lista.size(); i++) {
                            Consulta c = lista.get(i);
                            System.out.println((i + 1) + ") "
                                    + c.getDataHora().format(fmtHora) + " - "
                                    + c.getPaciente().getNome() + " - "
                                    + c.getMedico().getNome() + " - "
                                    + c.getStatus());
                        }
                    }
                } catch (Exception e) {
                    System.out.println("Data invalida");
                }
                System.out.println("Dia (dd/MM/yyyy): ");
                
            }

           else if (opcao == 5) {
                System.out.println("Dia da consulta (dd/MM/yyyy): ");
                try {
                    LocalDate dia = LocalDate.parse(sc.nextLine(), fmtDia);
                    ArrayList<Consulta> lista = clinica.consultaDias(dia);
                    if (lista.isEmpty()) {
                        System.out.println("Nenhuma consulta nesse dia");
                    } else {
                        for (int i = 0; i < lista.size(); i++) {
                            Consulta c = lista.get(i);
                            System.out.println((i + 1) + ") "
                                    + c.getDataHora().format(fmtHora) + " - "
                                    + c.getPaciente().getNome() + " - "
                                    + c.getMedico().getNome() + " - "
                                    + c.getStatus());
                        }
                    }
                    System.out.println("Numero da consulta: ");
                    int numero = Integer.parseInt(sc.nextLine());

                    if (numero >= 1 && numero <= lista.size()) {
                Consulta c = lista.get(numero - 1);
                if (c.realizar()) {
                    System.out.println("Consulta realizada");
                } else {
                    System.out.println("So e possivel realizar consultas agendadas");
                }
                } else {
                    System.out.println("Numero invalido");
                }
            } catch (Exception e) {
            System.out.println("Data ou numero invalido");
            }


                
            }

            else if (opcao == 6) {
                System.out.println("Dia da consulta (dd/MM/yyyy): ");
                try {
                    LocalDate dia = LocalDate.parse(sc.nextLine(), fmtDia);
                    ArrayList<Consulta> lista = clinica.consultaDias(dia);
                    if (lista.isEmpty()) {
                        System.out.println("Nenhuma consulta nesse dia");
                    } else {
                        for (int i = 0; i < lista.size(); i++) {
                            Consulta c = lista.get(i);
                            System.out.println((i + 1) + ") "
                                    + c.getDataHora().format(fmtHora) + " - "
                                    + c.getPaciente().getNome() + " - "
                                    + c.getMedico().getNome() + " - "
                                    + c.getStatus());
                        }
                    }
                    System.out.println("Numero da consulta: ");
                    int numero = Integer.parseInt(sc.nextLine());

                    if (numero >= 1 && numero <= lista.size()) {
                Consulta c = lista.get(numero - 1);
                if (c.cancelar(LocalDateTime.now())) {
                    System.out.println("Consulta cancelada");
                } else {
                    System.out.println("So e possivel cancelar consultas agendadas");
                }
                } else {
                    System.out.println("Numero invalido");
                }
            } catch (Exception e) {
            System.out.println("Data ou numero invalido");
            }
            }

            else if (opcao == 7) {
                System.out.println("Faturamento: R$ " + clinica.faturamento());
                System.out.println("Realizadas: " + clinica.contarPorStatus(StatusConsulta.REALIZADA));
                System.out.println("Canceladas: " + clinica.contarPorStatus(StatusConsulta.CANCELADA));
                System.out.println("Agendadas: " + clinica.contarPorStatus(StatusConsulta.AGENDADA));
            }

            else if (opcao == 8) {
                System.out.println("Encerrando...");
                break;
            } else {
                System.out.println("Opcao invalida");
            }



        }

    sc.close();
}}
