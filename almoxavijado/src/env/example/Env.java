package example;

// Environment code for project almoxavijado

import jason.asSyntax.*;
import jason.environment.*;
import jason.asSyntax.parser.*;

import java.text.ParseException;
import java.util.Random;
import java.util.logging.*;

public class Env extends Environment {

    String sortearPeca()
    {
        Random gerador = new Random();
        int sorteado = gerador.nextInt(3);

        if (sorteado == 0)
        {
            return "peca(peq)";
        }
        
        if(sorteado == 1)
        {
            return "peca(med)";
        }

        if(sorteado == 2)
        {
            return "peca(gra)";
        }

        return "";
    }

    private Logger logger = Logger.getLogger("almoxavijado."+Env.class.getName());
    String peca_sorteada = sortearPeca();

    int r1Viagens = 5;
    int r2Viagens = 3;
    Boolean r1Pode = true;
    Boolean r2Pode = true;

    /** Called before the MAS execution with the args informed in .mas2j */
    @Override
    public void init(String[] args) {
        super.init(args);
        try {
            addPercept(ASSyntax.parseLiteral("dia(quarta)"));
            addPercept(ASSyntax.parseLiteral("dia(19)"));
            addPercept(ASSyntax.parseLiteral(peca_sorteada));

        } catch (/*ParseException |*/ Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public boolean executeAction(String agName, Structure action) {

        //checar se tem viagem
        if (agName.equals("r1") && r1Viagens <= 0)
        {
            logger.info("r1 está cansado chefe");
            r1Pode = false;
        }

        if (agName.equals("r2") && r2Viagens <= 0)
        {
            logger.info("r2 está cansado chefe");
            r2Pode = false;
        }

        //logger.info("executing: "+action+", but not implemented!");
        if (agName.equals("r1") && action.toString().equals("guardar(peq)") 
        && r1Pode == true) { 

             logger.info(agName + " está guardando peca pequena....");
             r1Viagens -= 1;

        }else if (agName.equals("r2") && action.toString().equals("guardar(med)")
        && r2Pode == true) {
            logger.info(agName + " está guardando peca media....");
            r2Viagens -= 1;
        }else if (agName.equals("r2") && action.toString().equals("guardar(gra)")
        && r1Pode == true && r2Pode == true) {
            logger.info("r1 e r2 está guardando peca grande....");

            r1Viagens -= 1;
            r2Viagens -= 1;
        }else
        {
            //logger.info("executing: " + action + ", but not implemented");
            //return true; //não faz nada
        }

        try {
            removePercept(ASSyntax.parseLiteral(peca_sorteada));
            peca_sorteada = sortearPeca();

            Thread.sleep(4000);

            logger.info("uma nova peça está sendo colocado no almoxarifado");

            addPercept(ASSyntax.parseLiteral(peca_sorteada));

        } catch (/*ParseException |*/ Exception e) {
            e.printStackTrace();
        }


        return true; // the action was executed with success
    }

    /** Called before the end of MAS execution */
    @Override
    public void stop() {
        super.stop();
    }
}
