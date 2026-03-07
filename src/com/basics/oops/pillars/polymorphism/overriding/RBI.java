package com.basics.oops.pillars.polymorphism.overriding;

public class RBI {
    double rateOfIntrest(){
        return 6.8;
    }
}
class HDFC extends RBI{
    @Override
    double rateOfIntrest(){
        return 7.2;
    }
}
class ICICI extends RBI {
    @Override
    double rateOfIntrest() {
        return 7.2;
    }
}
class Canara extends RBI{
    @Override
    double rateOfIntrest(){
        return 7.9;
    }
    public static void main(String[] args) {
        // Upcasting -> Parent obj = new Child();
        RBI rbi = new RBI();
        HDFC hdfc = new HDFC();
        ICICI icici = new ICICI();
        Canara canara = new Canara();
        System.out.println("The ROI of RBI: " + rbi.rateOfIntrest() + "%");
        System.out.println("The ROI of HDFC: " + hdfc.rateOfIntrest() + "%");
        System.out.println("The ROI of ICICI: " + icici.rateOfIntrest() + "%");
        System.out.println("The ROI of Canara: " + canara.rateOfIntrest() + "%");
    }
}