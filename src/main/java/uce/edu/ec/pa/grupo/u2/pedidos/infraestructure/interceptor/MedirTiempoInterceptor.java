package uce.edu.ec.pa.grupo.u2.pedidos.infraestructure.interceptor;

import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.model.Auditoria;
import uce.edu.ec.pa.grupo.u2.pedidos.domain.repository.AuditoriaRepository;

@Interceptor
@MedirTiempo
@Priority(Interceptor.Priority.APPLICATION)
public class MedirTiempoInterceptor {

    @Inject
    private AuditoriaRepository auditoriaRepository;

    @AroundInvoke
    public Object medirTiempo(InvocationContext context) throws Exception {
        long inicio = System.currentTimeMillis();
        Object resultado = context.proceed();
        long fin = System.currentTimeMillis();
        System.out.println(
                "Tiempo de ejecución del método " + context.getMethod().getName() + ": " + (fin - inicio) + " ms");

        Auditoria auditoria = new Auditoria();

        auditoria.setNombreMetodo(context.getMethod().getName());
        auditoria.setTiempoEjecucion(fin - inicio);
        this.auditoriaRepository.create(auditoria);

        return resultado;

    }
}
