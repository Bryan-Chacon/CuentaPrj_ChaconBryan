import java.util.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

public class Cuenta {
    private String codCuenta = "cta-";
    private double saldo;
    private String nombreCuentaHabiente;
    private String fechaCreacion;
    private int cantDepositosRealizados;
    private int cantRetirosExitososRealizados;
    private static int cantCuentasCreadas = 0;
    
    public Cuenta(String nombreCuentaHabiente, double pSaldo) {
        cantCuentasCreadas++;
        codCuenta = codCuenta + cantCuentasCreadas;
        saldo = pSaldo;
        this.nombreCuentaHabiente = nombreCuentaHabiente;
        fechaCreacion = establecerFechaActual();
        cantDepositosRealizados = 0;
        cantRetirosExitososRealizados = 0;
    }
    
    public Cuenta(double pSaldo) {
          this("Falta de asignar", pSaldo);
    }
    
    public void setNombreCuentaHabiente(String pNombreCuentaHabiente) {
        this.nombreCuentaHabiente = pNombreCuentaHabiente;
    }
    public String getNombreCuentaHabiente() {
    return nombreCuentaHabiente; 
    }
    
    private String establecerFechaActual() {
        Date fecha = new Date(System.currentTimeMillis());
        DateFormat formatoFecha = new SimpleDateFormat("dd/MM/yy HH:mm:ss");
        return formatoFecha.format(fecha);
    }
    
    public String getCodCuenta() {
        return codCuenta;
    }
    
    public double getSaldo() {
        return saldo;
    }
    
    public double depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            cantDepositosRealizados++;
        }
        return saldo;
    }
    
    public double retirar(double monto) {
        if (validarRetiro(monto)) {
        saldo -= monto;
        cantRetirosExitososRealizados++;
        }
        return saldo;
    }
    
    private boolean validarRetiro(double monto) {
        return monto <= saldo;
    }
    
    public static int getCantCuentasCreadas() {
        return cantCuentasCreadas;
    }
    
    public String toString() {
        return "Cuenta:" + codCuenta + "\nCuentahabiente: " + nombreCuentaHabiente
             + "\nSaldo: " + saldo + "\nFecha de creación: " + fechaCreacion
             + "\nDepósitos realizados: " + cantDepositosRealizados
             + "\nRetiros exitosos: " + cantRetirosExitososRealizados;
    }
    
}



