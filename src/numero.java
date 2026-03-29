public class numero {
    private double num;
    private String op;
    public numero(){
     this.num =0;
     this.op = "vazio";
    }

    public void setNum(double num1) {
        this.num = num1;
    }

    public double getNum() {
        return this.num;
    }

    public String getOp() {
        return op;
    }

    public void setOp(String op) {
        this.op = op;
    }
}
