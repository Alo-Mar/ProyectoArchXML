/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package archivo;

/**
 *
 * @author 06alo
 */


import modelo.Huesped;
import org.w3c.dom.*;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que gestiona la creación y lectura del archivo XML de Huéspedes.
 * Equivalente a la clase CRUDArchivoTexto pero para archivos XML.
 */
public class ArchivoXML {

    private static final String NOMBRE_ARCHIVO = "huespedes.xml";

    /**
     * Crea (o sobreescribe) el archivo XML con la lista de huéspedes recibida.
     *
     * @param listaHuespedes Lista de objetos Huesped a guardar.
     * @throws Exception Si ocurre algún error al crear el archivo.
     */
    public void crearXML(List<Huesped> listaHuespedes) throws Exception {

        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        DOMImplementation implementation = builder.getDOMImplementation();

        // Documento con nodo raíz "huespedes"
        Document document = implementation.createDocument(null, "huespedes", null);
        document.setXmlVersion("1.0");

        Element raiz = document.getDocumentElement();

        for (Huesped h : listaHuespedes) {
            // Nodo <HUESPED>
            Element itemNode = document.createElement("HUESPED");

            // <ID>
            Element idNode = document.createElement("ID");
            idNode.appendChild(document.createTextNode(String.valueOf(h.getIdHuesped())));
            itemNode.appendChild(idNode);

            // <NOMBRE>
            Element nombreNode = document.createElement("NOMBRE");
            nombreNode.appendChild(document.createTextNode(h.getNombre()));
            itemNode.appendChild(nombreNode);

            // <APELLIDOS>
            Element apellidosNode = document.createElement("APELLIDOS");
            apellidosNode.appendChild(document.createTextNode(h.getApellidos()));
            itemNode.appendChild(apellidosNode);

            // <PROCEDENCIA>
            Element procedenciaNode = document.createElement("PROCEDENCIA");
            procedenciaNode.appendChild(document.createTextNode(h.getProcedencia()));
            itemNode.appendChild(procedenciaNode);

            raiz.appendChild(itemNode);
        }

        // Transformar DOM a archivo físico con formato legible
        Transformer transformer = TransformerFactory.newInstance().newTransformer();
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");

        Source source = new DOMSource(document);
        Result result = new StreamResult(new File(NOMBRE_ARCHIVO));
        transformer.transform(source, result);
    }

    /**
     * Lee el archivo XML y devuelve la lista de huéspedes almacenados.
     *
     * @return Lista de objetos Huesped leídos del XML.
     * @throws Exception Si el archivo no existe o hay error al parsear.
     */
    public List<Huesped> leerXML() throws Exception {
        List<Huesped> lista = new ArrayList<>();

        File archivo = new File(NOMBRE_ARCHIVO);
        if (!archivo.exists()) {
            return lista; // Archivo aún no creado, devuelve lista vacía
        }

        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder documentBuilder = factory.newDocumentBuilder();
        Document document = documentBuilder.parse(archivo);
        document.getDocumentElement().normalize();

        NodeList nodos = document.getElementsByTagName("HUESPED");

        for (int i = 0; i < nodos.getLength(); i++) {
            Node nodo = nodos.item(i);
            if (nodo.getNodeType() == Node.ELEMENT_NODE) {
                Element element = (Element) nodo;

                int id = Integer.parseInt(
                        element.getElementsByTagName("ID").item(0).getTextContent().trim());
                String nombre = element.getElementsByTagName("NOMBRE").item(0).getTextContent().trim();
                String apellidos = element.getElementsByTagName("APELLIDOS").item(0).getTextContent().trim();
                String procedencia = element.getElementsByTagName("PROCEDENCIA").item(0).getTextContent().trim();

                lista.add(new Huesped(id, nombre, apellidos, procedencia));
            }
        }

        return lista;
    }

    /**
     * Agrega un nuevo huésped al archivo XML existente (si existe)
     * o crea el archivo con ese huésped si no existe.
     *
     * @param huesped Huésped a agregar.
     * @throws Exception Si ocurre algún error.
     */
    public void agregarHuesped(Huesped huesped) throws Exception {
        List<Huesped> lista = leerXML();
        lista.add(huesped);
        crearXML(lista);
    }
}