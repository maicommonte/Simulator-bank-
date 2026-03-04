public class ContaBancaria{
        private String titular; 
        private double saldo;  

        public ContaBancaria(String titular){
            this.titular = titular;
            this.saldo = 0;
        }     
        public void depositar (double valor){
            if (valor <= 0){
                System.out.println("valor de deposito invalido.");
                return; 
            }
            saldo += valor;
            System.out.println("Deposito realizado com sucesso");
        }
        public void sacar(double valor){
            if (valor <= 0){
                System.out.println("Valor de saque invalido.");
                return;
            }
            if (valor > saldo){
                System.out.println("Saldo insuficiente");  
                return;
            }

            saldo -= valor;
            System.out.println("Saque realizado com sucesso.");
        }
        public double  getSaldo(){
            return saldo;
        }
        public String getTitular(){
            return titular;
        }
    }                  
        

