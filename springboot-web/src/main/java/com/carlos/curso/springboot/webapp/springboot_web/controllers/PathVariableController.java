package com.carlos.curso.springboot.webapp.springboot_web.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.carlos.curso.springboot.webapp.springboot_web.Model.Usuario;
import com.carlos.curso.springboot.webapp.springboot_web.Model.Dto.ParametrosDto;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api/var")
public class PathVariableController {

    @Value("${config.username}")
    private String usuario;

    //@Value("${config.message}")
    //private String mensaje;

    @Value("${config.listOfValues}")
    private List<String> listaValores;

    @Value("${config.code}")
    private Integer codigo;

    @Value("#{'${config.listOfValues}'.toUpperCase().split(',')}")
    private List<String> listaValores2;
    
    @Value("#{'${config.listOfValues}'.toUpperCase()}")
    private String valores2;

    @Value("#{${config.valuesMap}}")
    private Map<String, Object> valoresMap;

    @Value("#{${config.valuesMap}.producto}")
    private String producto;

    @Value("#{${config.valuesMap}.precio}")
    private String precio;

    @Autowired
    private Environment environment; 

    @GetMapping("/baz/{mensaje}")
    public ParametrosDto baz(@PathVariable String mensaje) {

        ParametrosDto param = new ParametrosDto();
        param.setMensaje(mensaje);
        return param;
    }

    @GetMapping("/mix/{producto}/{id}")
    public Map<String, Object> mixPathVaribale(@PathVariable String producto, @PathVariable Long id) {

        Map<String, Object> json = new HashMap<>();
        json.put("producto", producto);
        json.put("id", id);

        return json;
    }

    @PostMapping("/crear")
    public Usuario crear(@RequestBody Usuario usuario) {

        usuario.setNombre(usuario.getNombre().toUpperCase());

        return usuario;
    }

    @GetMapping("/valores")
    public Map<String, Object> valores(@Value("${config.message}") String mensaje) {
        
        Map<String, Object> jsonMap= new HashMap<>();
        jsonMap.put("usuario", usuario);
        jsonMap.put("mensaje", mensaje);
        jsonMap.put("codigo", codigo);
        jsonMap.put("listaValores", listaValores);
        jsonMap.put("listaValores2", listaValores2);
        jsonMap.put("valores2", valores2);
        jsonMap.put("valuesMap", valoresMap);
        jsonMap.put("producto", producto);
        jsonMap.put("precio", precio);
        jsonMap.put("mensaje2", environment.getProperty("config.message"));
        jsonMap.put("codigo2", Integer.parseInt((environment.getProperty("config.code"))));
        jsonMap.put("codigo3", (environment.getProperty("config.code", Integer.class)));

        return jsonMap;
    }
    

}
