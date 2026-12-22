package Clinica.OO;

import java.time.LocalDateTime;
import java.time.Duration;
public class Consulta {
    private LocalDateTime canceladaEm = null;
    private Paciente paciente;
    private Medico medico;
    private LocalDateTime dataHora;
    private StatusConsulta status = StatusConsulta.AGENDADA;
    
    public Consulta(Paciente paciente, Medico medico, LocalDateTime dataHora) {
        this.paciente = paciente;
        this.medico = medico;
        this.dataHora = dataHora;

    }
    public Paciente getPaciente() {
        return paciente;
    }
    public Medico getMedico() {
        return medico;
    }
    public LocalDateTime getDataHora() {
        return dataHora;
    }
 

    
    public StatusConsulta getStatus() {
        return status;
    }
    public boolean realizar() {
        if (status == StatusConsulta.AGENDADA) {
            status = StatusConsulta.REALIZADA;
            return true;
        }
        return false;
    }
    public boolean cancelar(LocalDateTime agora) {
        if (status == StatusConsulta.AGENDADA) {
            canceladaEm = agora;
            status = StatusConsulta.CANCELADA;
            return true;
            
        }
        return false;
        
    }

    public double valorCobrado(){
        double valor = medico.getEspecialidade().getValor();

            if (status == StatusConsulta.REALIZADA) {
            return valor;
            }
            if (status == StatusConsulta.CANCELADA
                    && Duration.between(canceladaEm, dataHora).toHours() < 24) {
                return valor * 0.5;
            }
            return 0;

    }


}
