package com.lms.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import com.lms.model.Mentor;
import com.lms.modelType.Status;


@Repository
public interface MentorRepository extends MongoRepository<Mentor, String>{

	Optional<Mentor>  findByEmail(String email);
	boolean existsByEmail(String email);
	@Query("""
		    {
		      $and: [
		        { $or: [
		            { name: { $regex: ?0, $options: 'i' } },
		            { email: { $regex: ?0, $options: 'i' } }
		        ]},
		        { emailVerified: { $in: ?1 } },
		        { status: { $in: ?2 } }
		      ]
		    }
		    """)
		    Page<Mentor> searchMentors(
		            String search,
		            Boolean[] emailVerified,
		            Status[] status,
		            Pageable pageable
		    );
	
	
}
