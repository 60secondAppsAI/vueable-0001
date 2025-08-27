export function formatDate(dateString) {

	if (dateString !== null) {
		const date = new Date(dateString);
		const months = ['Jan', 'Feb', 'Mar', 'Apr', 'May', 'Jun', 'Jul', 'Aug', 'Sep', 'Oct', 'Nov', 'Dec'];
		const day = String(date.getDate()).padStart(2, '0');
		const monthAbbreviation = months[date.getMonth()];
		const year = date.getFullYear();
		return `${day} ${monthAbbreviation} ${year}`;
	}
	// Handle the case when dateString is null or invalid
	return '';
}

export function formatCurrency(value) {
	
	console.log('Raw value:', value);
	
	const number = parseFloat(value);
	
	if (isNaN(number)) {
		return '';
	}
	
	return number.toLocaleString('en-US', {
		style: 'currency',
		currency: 'USD',
		minimumFractionDigits: 2,
		maximumFractionDigits: 2
	});
}
  
export function	formatTime(dateString) {
	
	if(dateString !== null){
		const date = new Date(dateString);
		return `${(date.getMonth() + 1).toString().padStart(2, '0')}-${date.getDate().toString().padStart(2, '0')}-${date.getFullYear()} ${date.getHours().toString().padStart(2, '0')}:${date.getMinutes().toString().padStart(2, '0')} EST`;
	}
	// Format the date here as needed, for example:
}  

/**
 * Builds a table columns array with UI sort state applied.
 * @param {Array} columns - The base columns array (with `visible`, `key`, `dataIndex`, `sorter`).
 * @param {string} sortBy - Column key currently sorted by.
 * @param {"asc"|"desc"} sortOrder - Sort order.
 * @returns {Array} - Columns with Ant Design sort state props.
 */
export function buildColumnsBound(columns, sortBy, sortOrder) {
	
	const uiOrder = sortOrder === 'asc' ? 'ascend' : 'descend';
	
	return columns
		.filter(c => c.visible)
		.map(c => ({
		      ...c,
		      key: c.key || c.dataIndex,
		      sorter: c.sorter ?? true,
		      sortDirections: ['ascend', 'descend'],   // no cleared state
		      sortOrder: c.dataIndex === sortBy ? uiOrder : null,
	}));
}  


export function toggleView() {
	this.isTableView = !this.isTableView;
}

export function onTableChange(arg1, arg2, arg3) {
	  // 1) TOP <a-pagination> branch: @change(page, pageSize) or @showSizeChange(current, size)
	  if (Number.isFinite(arg1)) {
	    const page = Number(arg1);
	    const size = Number(arg2);
	
	    if (Number.isFinite(page)) this.pagination.current = page;
	    if (Number.isFinite(size)) this.pagination.pageSize = size;
	
	  // 2) TABLE branch: @change(paginationObj, filters, sorter)
	  } else if (arg3 && typeof arg3 === 'object') {
	    const sorter = arg3 || {};
	    if (sorter.field) {
	      // Normalize sorter.order; if cleared, flip to next sensible state
	      const isNewField = sorter.field !== this.sortBy;
	      const next =
	        sorter.order === 'ascend'  ? 'asc'  :
	        sorter.order === 'descend' ? 'desc' :
	        isNewField                 ? 'asc'  : (this.sortOrder === 'asc' ? 'desc' : 'asc');
	
	      this.sortBy = sorter.field;
	      this.sortOrder = next;
	    }
	
	    // Even with :pagination="false", Ant Table still passes a pagination obj sometimes.
	    // Only read it if present and sane.
	    const p = arg1;
	    if (p && typeof p === 'object') {
	      if (Number.isFinite(Number(p.current))) this.pagination.current = Number(p.current);
	      if (Number.isFinite(Number(p.pageSize))) this.pagination.pageSize = Number(p.pageSize);
	    }
	  }
	
	  // Emit/fetch using unified state
	  const current = Number(this.pagination.current) || 1;
	  const size = Number(this.pagination.pageSize) || 50;
	  
	  this.requestPage = current-1;
	  this.requestPageSize = size;
	
	  this.emitPageRequest();
}

export function handleSizeChange(_current, size) {
      const pageSize = Number(size) || this.pagination.pageSize;

      this.pagination.pageSize = pageSize;
      this.pagination.current = 1;

      const pageZero = this.pagination.current - 1; // 0 is first page
      
	  this.requestPage = pageZero;
	  this.requestPageSize = pageSize;
	
	  this.emitPageRequest();
}

export function initializeColumns() {
	this.columns = this.columns.filter(item => item.visible);
}
