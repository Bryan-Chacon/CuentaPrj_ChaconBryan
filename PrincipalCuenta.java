import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PrincipalCuenta {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Cuenta> cuentas = new ArrayList<>();
        int actual = -1;

        System.out.println("======================================");
        System.out.println("   Sistema de cuentas");
        System.out.println("======================================");

        boolean salir = false;
        while (!salir) {
            System.out.println("\nMenú principal");
            System.out.println("1) Crear Cuenta");
            System.out.println("2) Cantidad cuentas creadas");
            System.out.println("3) Listar cuentas");
            System.out.println("4) Seleccionar cuenta actual");
            System.out.println("5) Asignar nombre del cuenta habiente");
            System.out.println("6) Depositar");
            System.out.println("7) Retirar");
            System.out.println("8) Consultar Saldo");
            System.out.println("9) Consultar estado de la cuenta");
            System.out.println("0) Salir");
            System.out.print("Opción: ");
            String op = sc.nextLine().trim();
            
            switch (op) {
                case "1" : {
                     System.out.print("Nombre del cuentahabiente u omitir nombre: ");
                     String nombre = sc.nextLine().trim();
                     System.out.print("Saldo inicial: ");
                     String linea = sc.nextLine().trim();
                     double saldo=0;
                     try {
                         saldo = Double.parseDouble(linea);
                        } catch (NumberFormatException e) {
                            System.out.println("Saldo inválido, no se creó la cuenta.");
                            break;
                        }
                        Cuenta c;
                        
                        if (nombre.isEmpty()) {
                            c = new Cuenta(saldo);
                        } else {
                            c = new Cuenta(nombre, saldo);
                        }
                        cuentas.add(c);
                        actual = cuentas.size() - 1;
                        System.out.println("Cuenta creada y seleccionada (índice " + actual + ").");
                        break;}
                case "2": {
                    System.out.println("Total de cuentas creadas: " + Cuenta.getCantCuentasCreadas());
                    break;
                }
                case "3" : {
                     if (cuentas.isEmpty()) {
                        System.out.println("No hay cuentas creadas aún.");
                    } else {
                        System.out.println("\nÍndice | Código  | Cuentahabiente  | Saldo");
                        for (int i = 0; i < cuentas.size(); i++) {
                            Cuenta c = cuentas.get(i);
                            System.out.printf("  %d    | %-12s | %-21s | %.2f%n",
                                    i,
                                    c.getCodCuenta(), c.getNombreCuentaHabiente(), c.getSaldo());
                        }
                    }
                    break;
                }
                case "4" : {
                    if (cuentas.isEmpty()) {
                        System.out.println("Cree una cuenta primero.");
                        break;
                    }
                    System.out.print("Índice de la cuenta a seleccionar: ");
                    String idxS = sc.nextLine().trim();
                    try {
                        int idx = Integer.parseInt(idxS);
                        if (idx >= 0 && idx < cuentas.size()) {
                            actual = idx;
                            System.out.println("Cuenta índice " + actual + " seleccionado.");
                        } else {
                            System.out.println("Índice fuera de rango.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Índice inválido.");
                    }
                    break;
                }
                case "5" : {
                    if (actual < 0 || cuentas.isEmpty()) {
                        System.out.println("Debe seleccionar una cuenta primero.");
                        break;
                    }
                    System.out.print("Nombre del cuentahabiente: ");
                    String nombre = sc.nextLine().trim();
                    cuentas.get(actual).setNombreCuentaHabiente(nombre);
                    System.out.println("Nombre asignado correctamenta");
                    break;
                }
                case "6" : { 
                    if (actual < 0 || cuentas.isEmpty()) {
                        System.out.println("Debe seleccionar una cuenta primero.");
                        break;
                    }
                    System.out.print("Monto a depositar: ");
                    String lineaMonto = sc.nextLine().trim();
                    double monto;
                    try {
                        monto = Double.parseDouble(lineaMonto);
                    } catch (NumberFormatException e) {
                        System.out.println("Monto inválido.");
                        break;
                    }
                    if (monto <= 0) {
                        System.out.println("El monto debe ser mayor a cero.");
                        break;
                    }
                    double nuevoSaldo = cuentas.get(actual).depositar(monto);
                    System.out.printf("Depósito exitoso, su nuevo saldo es: %.2f%n", nuevoSaldo);
                    break;
    
                }
                case "7" : {
                     if (actual < 0 || cuentas.isEmpty()) {
                        System.out.println("Debe seleccionar una cuenta primero (opción 4).");
                        break;
                    }
                    System.out.print("Monto a retirar: ");
                    String lineaMonto = sc.nextLine().trim();
                    double monto;
                    try {
                        monto = Double.parseDouble(lineaMonto);
                    } catch (NumberFormatException e) {
                        System.out.println("Monto inválido. No se realizó el retiro.");
                        break;
                    }
                    if (monto <= 0) {
                        System.out.println("El monto debe ser mayor a cero.");
                        break;
                    }
                    double saldoAntes = cuentas.get(actual).getSaldo();
                    double nuevoSaldo = cuentas.get(actual).retirar(monto);
                    if (nuevoSaldo < saldoAntes) {
                        System.out.printf("Retiro exitoso. Nuevo saldo: %.2f%n", nuevoSaldo);
                    } else {
                        System.out.println("Fondos insuficientes. El retiro no fue procesado.");
                        System.out.printf("Saldo actual: %.2f%n", nuevoSaldo);
                    }
                    break;
                }
                case "8" : {
                      if (actual < 0 || cuentas.isEmpty()) {
                        System.out.println("Debe seleccionar una cuenta primero.");
                        break;
                    }
                    System.out.printf("Saldo actual: %.2f%n", cuentas.get(actual).getSaldo());
                    break;
                }
                case "9" : {
                    if (actual < 0 || cuentas.isEmpty()) {
                        System.out.println("Debe seleccionar una cuenta primero.");
                        break;
                    }
                    System.out.println(cuentas.get(actual).toString());
                    break;
                }
                case "10" : {
                    salir = true;
                    System.out.println("¡Hasta luego!");
                    break;
                }
                default:
                    System.out.println("Opción inválida.");
                }
            }
            sc.close();
        }
    }
            
