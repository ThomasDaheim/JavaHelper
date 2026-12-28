/*
 * Copyright (c) 2014ff Thomas Feuster
 * All rights reserved.
 * 
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions
 * 1. Redistributions of source code must retain the above copyright
 *    notice, this list of conditions and the following disclaimer.
 * 2. Redistributions in binary form must reproduce the above copyright
 *    notice, this list of conditions and the following disclaimer in the
 *    documentation and/or other materials provided with the distribution.
 * 3. The name of the author may not be used to endorse or promote products
 *    derived from this software without specific prior written permission.
 * 
 * THIS SOFTWARE IS PROVIDED BY THE AUTHOR ``AS IS'' AND ANY EXPRESS OR
 * IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED WARRANTIES
 * OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE DISCLAIMED.
 * IN NO EVENT SHALL THE AUTHOR BE LIABLE FOR ANY DIRECT, INDIRECT,
 * INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES (INCLUDING, BUT
 * NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES; LOSS OF USE,
 * DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND ON ANY
 * THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT
 * (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF
 * THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */
package tf.helper.doundo;

import java.util.List;
import javafx.beans.property.IntegerProperty;

/**
 * Methods a vaild stack of do / undo actions needs to have.
 * The optional parameter key allows to have different sets of stacks for different keys, e.g. as done in DoUndoManager
 * @author thomas
 */
public interface IDoUndoStack {
    abstract public boolean addDoneAction(final IDoUndoAction action, String... key);
    abstract public boolean addDoneActions(final List<IDoUndoAction> actions, String... key);
    
    /**
     * Forget the last done action, e.g. since it turned out that nothing has changed. It is neither undone nor can it be redone.
     * 
     * @param action the action to forget
     * @param key optional key of the stack
     * @return true, if the action was the last one done and has been removed, otherwise nothing has changed
     */
    abstract public boolean removeLastDoneAction(final IDoUndoAction action, String... key);
    
    abstract public boolean clear(String... key);
    abstract public boolean clearAll();
    
    abstract public boolean canDo(String... key);
    abstract public boolean canUndo(String... key);
    
    abstract public int getDoStackSize(String... key);
    abstract public int getUndoStackSize(String... key);

    abstract public boolean singleUndo(String... key);
    abstract public boolean singleDo(String... key);
    
    abstract public boolean rollBack(String... key);
    abstract public boolean rollForward(String... key);
    
    abstract public IntegerProperty changeCountProperty();
    
    abstract public String getActionDescription(String... key);
}
