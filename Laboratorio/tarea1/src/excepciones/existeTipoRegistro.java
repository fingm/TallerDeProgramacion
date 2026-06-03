package excepciones;

public class existeTipoRegistro extends Exception {
	private static final long serialVersionUID = -8384890246662942718L;

	public existeTipoRegistro(String info) {
		super(info);
	}
}
