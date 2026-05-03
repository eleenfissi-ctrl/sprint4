package com.alaa.parfum;
import org.junit.jupiter.api.Test;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.alaa.entities.Genre;
import com.alaa.entities.Parfum;
import com.alaa.parfum.service.ParfumService;
import com.alaa.repos.ParfumRepository;

@SpringBootTest
class ParfumApplicationTests {
    @Autowired
	private ParfumRepository parfumRepository;
	@Autowired
	 ParfumService parfumService;
	 @Test
	public void testFindParfum()
	{
	Parfum parf = parfumRepository.findById(1L).get();
	System.out.println(parf);
	}
    @Test
	public void testCreateParfum() {
	Parfum parf = new Parfum("Replay" ,156.0,new Date());
	parfumRepository.save(parf);}
	
	
	@Test
	public void testUpdateParfum()
	{
	Parfum parf = parfumRepository.findById(1L).get();
	parf.setPrixParfum(699.0);
	parfumRepository.save(parf);
	
	System.out.println(parf);
	}
	@Test
	public void testFindAllParfums()
	{
		List<Parfum> parfs = parfumRepository.findAll();
		for (Parfum p:parfs)
			 System.out.println(p);
		
	}

	
	@Test
	public  void findByNomParfum(){
	List<Parfum> parfs = parfumRepository.findByNomParfum("dior");
	for (Parfum p:parfs)
		 System.out.println(p);
	}
    @Test
    public void testFindByNomParfumContains()
    { 

    List<Parfum> p = parfumRepository.findByNomParfumContains("d");
    for (Parfum parf:p)
		System.out.println(parf);
	}
	@Test
	public void testFindByNomPrix()	{
	List<Parfum> parfs = parfumRepository.findByNomPrix("dior", 699.0);
	for (Parfum p:parfs)
		System.out.println(p);	
    }
	@Test
	public void testFindByGenre()	{
		Genre genre = new Genre();
		genre.setIdGenre(1L);
	    List<Parfum> parfs = parfumRepository.findByGenre(genre);
	    for (Parfum p:parfs)
		    System.out.println(p);	
	}
	@Test
	public void testFindByGenreIdGenre()	{
	List<Parfum> parfs = parfumRepository.findByGenreIdGenre(2L);
	for (Parfum p:parfs)
		System.out.println(p);	
	}
	@Test
	public void testFindByOrderByNomParfumAsc()	{
	List<Parfum> parfs = parfumRepository.findByOrderByNomParfumAsc();
	for (Parfum p:parfs)		
		System.out.println(p);	
	}
	@Test
	public void testTrierParfumsNomsPrix()	{
	List<Parfum> parfs = parfumRepository.trierParfumsNomsPrix();
    System.out.println("===== LISTE TRIÉE DES PARFUMS =====");
	for (Parfum p:parfs)	
		 System.out.println(p);	
    }
 

}
