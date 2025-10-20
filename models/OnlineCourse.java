
package models;

public class OnlineCourse extends Course{
	private String plataform;

	/**
	 * 
	 * @param title
	 * @param duration
     * @param professor
	 * @param plataform
	 */
	public OnlineCourse(String title, int duration, String professor, String plataform) {
		super(title, duration, professor);
		this.plataform = plataform;
	}

    public OnlineCourse(String title, int duration, String plataform) {
		super(title, duration);
		this.plataform = plataform;
	}
	/**
	 * @param plataform
	 */
	public String getPlataform() {
		return plataform;
	}
	public void setPlataform(String plataform) {
		this.plataform = plataform;
	}

	@Override()
	public String showInformation() {
		return "[Online] " + super.showInformation() + " - Plataform: " + plataform;
	}
}
