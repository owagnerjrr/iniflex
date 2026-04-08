import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/*
 Classe principal com execução do teste.
*/
public class Principal {

    public static void main(String[] args){

        List<Funcionario> funcionarios = new ArrayList<>();

        funcionarios.add(new Funcionario("Maria",LocalDate.of(2000,10,18),new BigDecimal("2009.44"),"Operador"));
        funcionarios.add(new Funcionario("João",LocalDate.of(1990,5,12),new BigDecimal("2284.38"),"Operador"));
        funcionarios.add(new Funcionario("Caio",LocalDate.of(1961,5,2),new BigDecimal("9836.14"),"Coordenador"));
        funcionarios.add(new Funcionario("Miguel",LocalDate.of(1988,10,14),new BigDecimal("19119.88"),"Diretor"));
        funcionarios.add(new Funcionario("Alice",LocalDate.of(1995,1,5),new BigDecimal("2234.68"),"Recepcionista"));
        funcionarios.add(new Funcionario("Heitor",LocalDate.of(1999,11,19),new BigDecimal("1582.72"),"Operador"));
        funcionarios.add(new Funcionario("Arthur",LocalDate.of(1993,3,31),new BigDecimal("4071.84"),"Contador"));
        funcionarios.add(new Funcionario("Laura",LocalDate.of(1994,7,8),new BigDecimal("3017.45"),"Gerente"));
        funcionarios.add(new Funcionario("Heloisa",LocalDate.of(2003,5,24),new BigDecimal("1606.85"),"Eletricista"));
        funcionarios.add(new Funcionario("Helena",LocalDate.of(1996,9,2),new BigDecimal("2799.93"),"Gerente"));

        // Remove João
        funcionarios.removeIf(f -> f.getNome().equals("João"));

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd/MM/yyyy");

        NumberFormat nf =
                NumberFormat.getInstance(new Locale("pt","BR"));

        System.out.println("LISTA FUNCIONÁRIOS");

        for(Funcionario f : funcionarios){

            System.out.println(
                    f.getNome()+" | "+
                    f.getDataNascimento().format(formatter)+" | "+
                    nf.format(f.getSalario())+" | "+
                    f.getFuncao()
            );
        }

        // Aumento 10%
        for(Funcionario f : funcionarios){

            f.setSalario(
                    f.getSalario()
                    .multiply(new BigDecimal("1.10"))
            );
        }

        // Agrupamento
        Map<String,List<Funcionario>> mapa =

                funcionarios.stream()

                .collect(
                        Collectors.groupingBy(
                                Funcionario::getFuncao
                        )
                );

        System.out.println("\nAGRUPADOS");

        for(String funcao : mapa.keySet()){

            System.out.println(funcao);

            for(Funcionario f : mapa.get(funcao)){

                System.out.println("  "+f.getNome());
            }
        }

        // Aniversariantes
        System.out.println("\nANIVERSARIANTES");

        for(Funcionario f : funcionarios){

            if(f.getDataNascimento().getMonthValue()==10 ||
               f.getDataNascimento().getMonthValue()==12){

                System.out.println(f.getNome());
            }
        }

        // Mais velho
        Funcionario maisVelho =

                funcionarios.stream()

                .min(Comparator.comparing(
                        Funcionario::getDataNascimento
                )).get();

        int idade =

                Period.between(

                        maisVelho.getDataNascimento(),

                        LocalDate.now()

                ).getYears();

        System.out.println("\nMAIS VELHO");

        System.out.println(

                maisVelho.getNome()+
                " "+
                idade+
                " anos"

        );

        // Ordem alfabética
        System.out.println("\nORDEM ALFABÉTICA");

        funcionarios.stream()

                .sorted(Comparator.comparing(
                        Funcionario::getNome))

                .forEach(f ->
                        System.out.println(
                                f.getNome()
                        )
                );

        // Soma salários
        BigDecimal total =

                funcionarios.stream()

                .map(Funcionario::getSalario)

                .reduce(
                        BigDecimal.ZERO,
                        BigDecimal::add
                );

        System.out.println("\nTOTAL SALÁRIOS");

        System.out.println(
                nf.format(total)
        );

        // Salários mínimos
        BigDecimal salarioMinimo =
                new BigDecimal("1212.00");

        System.out.println("\nSALÁRIOS MÍNIMOS");

        for(Funcionario f : funcionarios){

            BigDecimal qtd =

                    f.getSalario().divide(

                            salarioMinimo,

                            2,

                            RoundingMode.HALF_UP

                    );

            System.out.println(

                    f.getNome()+
                    " ganha "+
                    qtd+
                    " salários mínimos"

            );
        }

    }

}
