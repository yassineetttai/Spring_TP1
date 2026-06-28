package net.ettai.pres;

import net.ettai.dao.DaoImpl;
import net.ettai.dao.IDao;
import net.ettai.extension.DaoImplV2;
import net.ettai.metier.IMetier;
import net.ettai.metier.MetierImpl;

public class Pres1 {

    public static void main(String[] args) {
        IDao dao = new DaoImplV2();
        MetierImpl metier = new MetierImpl();
        metier.setDao(dao);
        System.out.println("RES = " + metier.calacul());
    }
}
