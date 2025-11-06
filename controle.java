public class controle {
    

public class controle {
    private tv ControleRemoto;

    public controle(tv ControleRemoto) {
        this.ControleRemoto = ControleRemoto;
    }
    public void LigaDesliga(){
        if(this.tv.isLigada()){
            this.tv.desligar();
        }else{
            this.tv.ligar();
        }
    }
    public void aumentarVolume() {
        this.tv.aumentarVolume();
    }
    public void diminuirVolume() {
        this.tv.diminuirVolume();
    }
    public void escolherCanal(int canal) {
        this.tv.escolherCanal(canal);
    }
    public void exibirInfo() {
        this.tv.exibirInfo();
    }
      
}

@Override
public String toString() {
    return "controle []";
}

@Override
protected Object clone() throws CloneNotSupportedException {
    // TODO Auto-generated method stub
    return super.clone();
}

@Override
public boolean equals(Object obj) {
    // TODO Auto-generated method stub
    return super.equals(obj);
}

@Override
protected void finalize() throws Throwable {
    // TODO Auto-generated method stub
    super.finalize();
}

@Override
public int hashCode() {
    // TODO Auto-generated method stub
    return super.hashCode();
}
}
