package Clinica.OO;
import java.time.LocalTime;
import java.util.ArrayList;

import java.time.LocalDateTime;
import java.time.LocalDate;
public class Clinica {
    private ArrayList<Paciente> pacientes = new ArrayList<>();
    private ArrayList<Medico> medicos = new ArrayList<>();
    private ArrayList<Consulta> consultas = new ArrayList<>();
    private LocalTime abertura = LocalTime.of(8, 0);
    private LocalTime fechamento = LocalTime.of(18, 0);
    


    public boolean agendar(Consulta c, LocalDateTime agora) {
    LocalTime hora = c.getDataHora().toLocalTime();
    if (c.getDataHora().isBefore(agora) || hora.isBefore(abertura) || hora.isAfter(fechamento)) {
        return false;
    }
    for (Consulta existente : consultas) {
        if (existente.getMedico() == c.getMedico()
                && existente.getStatus() == StatusConsulta.AGENDADA
                && existente.getDataHora().equals(c.getDataHora())) {
            return false;
        }
    }
    consultas.add(c);
    return true;
    }
    
    public ArrayList<Consulta> consultaDias(LocalDate dia){
        ArrayList<Consulta> resultado = new ArrayList<>();
        for (Consulta c : consultas) {
            if (c.getDataHora().toLocalDate().equals(dia)) {
                resultado.add(c);
            }
        }
        return resultado;
    }


    public void cadastraPaciente(Paciente p) {
        pacientes.add(p);
    }
    public void cadastroMedico(Medico m) {
        medicos.add(m);
    }

    public Paciente buscarPaciente(String nome) {
        for (Paciente p : pacientes) {
            if (p.getNome().equals(nome)) { return p; }
        }
        return null;
    }
    public Medico buscarMedico(String nome){
        for (Medico p : medicos) {
            if (p.getNome().equals(nome)) { return p; }
        }
        return null;
    }

    public double faturamento() {
        double total = 0;
        for (Consulta c : consultas) {
            total += c.valorCobrado();
        }
        return total;
    }

    public int contarPorStatus(StatusConsulta s) {
        int cont = 0;
        for (Consulta c : consultas) {
            if (c.getStatus() == s) { 
                cont += 1; 
            }
        }
        return cont;
        
    }






}
