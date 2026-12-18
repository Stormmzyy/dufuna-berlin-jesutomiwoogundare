package com.dufuna.berlin.jesutomiwoogundare.tax.repository;

import com.dufuna.berlin.jesutomiwoogundare.tax.entity.TaxBracket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Spring Data JPA repository for {@link TaxBracket} entities.
 */
public interface TaxBracketRepository extends JpaRepository<TaxBracket, Long> {

    /**
     * Returns every tax bracket ordered from the lowest to the highest lower bound.
     *
     * @return the brackets in ascending order of lower bound
     */
    List<TaxBracket> findAllByOrderByLowerBoundAsc();
}
