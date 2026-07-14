package interfaces;

import java.util.List;

public interface ICRUD<T, ID> {
	T salvar(T obj);
	void deletar(ID id);
	void alterar(T obj);
	T consultar(ID id);
	List<T> consultar();
}
