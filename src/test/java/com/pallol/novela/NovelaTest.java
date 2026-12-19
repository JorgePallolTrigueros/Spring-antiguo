package com.pallol.novela;

import com.pallol.novela.entities.Categoria;
import com.pallol.novela.entities.Novela;
import com.pallol.novela.repository.CategoriaRepository;
import com.pallol.novela.repository.NovelaRepository;
import com.pallol.novela.service.NovelaService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@BaseTemporal
class NovelaTest {
    @Autowired NovelaRepository novelaRepository;
    @Autowired CategoriaRepository categoriaRepository;
    @Autowired NovelaService novelaService;

    @Test
    @Transactional
    void novelaTest() {
        Categoria categoria = new Categoria();
        categoria.setNombre("Ficción");
        categoria = categoriaRepository.save(categoria);

        Novela novela = new Novela();
        novela.setAnotacion("Edición de prueba");
        novela.setDescripciong("Una historia en el puerto.");
        novela.setDescripcionp("Historia breve");
        novela.setNombre("El puerto");
        novela.setNotas("Primera edición");
        novela.setImagen("puerto.jpg");
        novela.setPrecio(100);
        novela.setCategoriaIdFk(categoria);
        novela = novelaService.creaOActualizaNovela(novela);
        Integer id = novela.getNovelaId();
        assertNotNull(id);
        assertEquals(id, novelaRepository.obtieneNovelaPorCategoria(categoria.getCategoriaId()).get(0).getNovelaId());

        novela.setNombre("El faro");
        novela = novelaService.creaOActualizaNovela(novela);
        assertEquals("El faro", novela.getNombre());
        novelaService.eliminaNovelaPorId(id);
        assertFalse(novelaRepository.existsById(id));
    }
}
