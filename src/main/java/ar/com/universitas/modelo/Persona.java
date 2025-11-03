package ar.com.universitas.modelo;

public class Persona {
    private Integer id;
    private String nombre;
    private String apellido;
    private String email;

    public Persona() {}
    public Persona(String n, String a, String e){ this.nombre=n; this.apellido=a; this.email=e; }
    public Persona(Integer id, String n, String a, String e){ this.id=id; this.nombre=n; this.apellido=a; this.email=e; }

    public Integer getId(){ return id; }
    public void setId(Integer id){ this.id=id; }
    public String getNombre(){ return nombre; }
    public void setNombre(String nombre){ this.nombre=nombre; }
    public String getApellido(){ return apellido; }
    public void setApellido(String apellido){ this.apellido=apellido; }
    public String getEmail(){ return email; }
    public void setEmail(String email){ this.email=email; }
}
