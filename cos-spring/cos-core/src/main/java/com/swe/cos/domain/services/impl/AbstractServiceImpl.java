/*
MIT License

Copyright (c) 2026 Omar Abdullwahhab

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
 */
package com.swe.cos.domain.services.impl;

import com.swe.cos.domain.repository.AbstractRepository;
import com.swe.cos.domain.services.AbstractService;

import java.util.List;


/**
 * Abstract service implementation.
 * @param <E> the entity type
 * @param <K> the entity id/key type
 * @param <R> the repository type
 */
public abstract class AbstractServiceImpl<E,K, R extends AbstractRepository<E,K>> implements AbstractService<E,K> {

    protected final R repository;

    public AbstractServiceImpl(R repository) {
        this.repository = repository;
    }

    @Override
    public E save(E entity) {
        return this.repository.save(entity);
    }

    @Override
    public E findById(K id) {
        return this.repository.findById(id).orElse(null);
    }

    @Override
    public void deleteById(K id) {
        this.repository.deleteById(id);
    }

    @Override
    public List<E> findAll() {
        return this.repository.findAll();
    }

    @Override
    public long count() {
        return this.repository.count();
    }
}
