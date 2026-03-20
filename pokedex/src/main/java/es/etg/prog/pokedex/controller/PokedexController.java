package es.etg.prog.pokedex.controller;

import es.etg.prog.pokedex.view.PokedexView;

public class PokedexController {
    private PokedexView pokedex;

    public PokedexController(PokedexView pokedex) {
        this.pokedex = pokedex;
    }
    void init(){
        do {
            monstrarMenu();
        } while (!leer.equals("salir"));


    }
    
}
